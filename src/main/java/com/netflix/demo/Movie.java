package com.netflix.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String category;
    private String description;
    private String videoUrl;

    public Movie() {}

    public Movie(String title, String category, String description, String videoUrl) {
        this.title = title;
        this.category = category;
        this.description = description;
        this.videoUrl = videoUrl;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getCategory() { return category; }
    public String getDescription() { return description; }
    public String getVideoUrl() { return videoUrl; }
}