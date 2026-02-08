package com.example.assilast;

import com.google.gson.annotations.SerializedName;

public class Post {

    private int id;
    private int userId;
    private String title;
    private String body;

    // 1. Empty Constructor (Required by some JSON parsers)
    public Post() {
    }

    // 2. Parameterized Constructor (Used for Screen A - POST request)
    public Post(int userId, String title, String body) {
        this.userId = userId;
        this.title = title;
        this.body = body;
    }

    // 3. Getters (Used to read data for the UI)
    public int getId() { return id; }
    public int getUserId() { return userId; }
    public String getTitle() { return title; }
    public String getBody() { return body; }

    // 4. Setters (Good practice for POJO classes)
    public void setId(int id) { this.id = id; }
    public void setUserId(int userId) { this.userId = userId; }
    public void setTitle(String title) { this.title = title; }
    public void setBody(String body) { this.body = body; }
}