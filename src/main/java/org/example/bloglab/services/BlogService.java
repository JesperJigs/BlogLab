package org.example.bloglab.services;

import org.example.bloglab.entities.BlogPost;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface BlogService {

    List<BlogPost> getAllBlogPosts();
    BlogPost getBlogPostById(Long id);
    BlogPost createBlogPost(BlogPost blogPost, String JwtUserId);
    BlogPost updateBlogPost(Long id, BlogPost blogPost, String JwtUserId);
    void deleteBlogPost(Long id, String JwtUserId, boolean isAdmin);
    long countBlogPosts();
}
