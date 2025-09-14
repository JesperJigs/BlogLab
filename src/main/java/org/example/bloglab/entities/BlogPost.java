package org.example.bloglab.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class BlogPost {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String content;
    private String userId;

    public BlogPost() {
    }

    public BlogPost(String title, String content, String userId) {
        this.title = title;
        this.content = content;
        this.userId = userId;
    }
    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}

    public String getTitle() {return title;}
    public void setTitle(String title) {this.title = title;}

    public String getContent() {return content;}
    public void setContent(String content) {this.content = content;}

    public String getUserId() {return userId;}
    public void setUserId(String userId) {this.userId = userId;}

    @Override
    public String toString() {
        return "id="+id+", title="+title+", content="+content+", userId="+userId;
    }
}


