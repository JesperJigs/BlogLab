package org.example.bloglab.services;

import org.example.bloglab.entities.BlogPost;
import org.example.bloglab.exceptions.ResourceNotFoundException;
import org.example.bloglab.exceptions.UnauthorizedException;
import org.example.bloglab.repositories.BlogRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BlogServiceImpl implements BlogService {

    private final BlogRepository blogRepository;

    public BlogServiceImpl(BlogRepository blogRepository) {this.blogRepository = blogRepository;}


    @Override
    public List<BlogPost> getAllBlogPosts() {
        List<BlogPost> blogPosts = blogRepository.findAll();
        if(blogPosts.isEmpty()){ throw new ResourceNotFoundException("No blog posts found"); }
        return blogPosts;
    }

    @Override
    public BlogPost getBlogPostById(Long id) {
        return blogRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No blog post found with id: " + id));

    }

    @Override
    public BlogPost createBlogPost(BlogPost blogPost, String JwtUserId) {
        blogPost.setUserId(JwtUserId);
        System.out.println("New blog post added by user: " + JwtUserId);
        return blogRepository.save(blogPost);
    }

    @Override
    public BlogPost updateBlogPost(Long id, BlogPost blogPost, String JwtUserId) {
        BlogPost updatedPost = blogRepository.findById(id)
               .orElseThrow(() -> new ResourceNotFoundException("No blog post found with id: " + blogPost.getId()));
        if(!updatedPost.getUserId().equals(JwtUserId)) { throw new UnauthorizedException("Invalid user id"); }
        updatedPost.setTitle(blogPost.getTitle());
        updatedPost.setContent(blogPost.getContent());
        return blogRepository.save(updatedPost);
    }

    @Override
    public void deleteBlogPost(Long id, String JwtUserId, boolean isAdmin) {
        BlogPost deletePost = getBlogPostById(id);
        if(!deletePost.getUserId().equals(JwtUserId) && !isAdmin) { throw new UnauthorizedException("Access denied. invalid user id or admin rights missing."); }
        blogRepository.delete(deletePost);

    }

    @Override
    public long countBlogPosts() {
        return blogRepository.count();
    }
}
