package com.educonnect.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "announcements")
public class Announcement {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    @Column(length=2000)
    private String message;
    private LocalDateTime postedAt;

    public Announcement(){}
    public Announcement(String title, String message){
        this.title = title;
        this.message = message;
        this.postedAt = LocalDateTime.now();
    }
    // getters/setters...
    public Long getId(){ return id; }
    public void setId(Long id){ this.id = id; }
    public String getTitle(){ return title; }
    public void setTitle(String title){ this.title = title; }
    public String getMessage(){ return message; }
    public void setMessage(String message){ this.message = message; }
    public LocalDateTime getPostedAt(){ return postedAt; }
    public void setPostedAt(LocalDateTime postedAt){ this.postedAt = postedAt; }
}
