package org.example.bloglab.controllers;

import org.example.bloglab.entities.BlogPost;
import org.example.bloglab.services.BlogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v2")
public class BlogController {

    private final BlogService blogService;

    @Autowired
    public BlogController(BlogService blogService) {
        this.blogService = blogService;
    }
    @GetMapping("/posts")
    public ResponseEntity<List<BlogPost>> getAllPosts() {
        List<BlogPost> allPosts = blogService.getAllBlogPosts();
        return new ResponseEntity<>(allPosts, HttpStatus.OK);
    }
    @GetMapping("/posts/{id}")
    public ResponseEntity<BlogPost> getBlogPost(@PathVariable Long id) {
        BlogPost blogpost = blogService.getBlogPostById(id);
        return new ResponseEntity<>(blogpost, HttpStatus.OK);

    }
    @PostMapping("/newpost")
    public ResponseEntity<BlogPost> createBlogPost(@RequestBody BlogPost blogpost, Authentication authentication) {
        String JwtUserId = authentication.getName();
        BlogPost newPost = blogService.createBlogPost(blogpost, JwtUserId);
        return ResponseEntity.ok(newPost);
    }
    @PutMapping("/updatepost")
    public ResponseEntity<BlogPost> updateBlogPost(@RequestBody BlogPost blogpost, Authentication authentication) {
        String JwtUserId = authentication.getName();
        BlogPost updatedPost = blogService.updateBlogPost(blogpost.getId(), blogpost, JwtUserId);
        return new ResponseEntity<>(updatedPost, HttpStatus.OK);
    }
    @DeleteMapping("/deletepost/{id}")
    public ResponseEntity<BlogPost> deleteBlogPost(@PathVariable Long id, Authentication authentication) {
        String JwtUserId = authentication.getName();
        boolean isAdmin = authentication.getAuthorities().stream().map(GrantedAuthority::getAuthority)
                .anyMatch(role -> role.equals("ROLE_admin"));

        blogService.deleteBlogPost(id, JwtUserId, isAdmin);
        return new ResponseEntity<>(HttpStatus.OK);

    }
    @GetMapping("/count")
    public ResponseEntity<Long> countBlogPosts() {
        return new ResponseEntity<>(blogService.countBlogPosts(), HttpStatus.OK);
    }





}
