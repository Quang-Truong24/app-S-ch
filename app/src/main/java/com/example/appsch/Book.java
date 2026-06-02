package com.example.appsch;

import java.io.Serializable;

public class Book implements Serializable {
    private String id;
    private String title;
    private String author;
    private String content;
    private int coverResourceId;

    public Book(String id, String title, String author, String content, int coverResourceId) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.content = content;
        this.coverResourceId = coverResourceId;
    }

    // Constructor rút gọn để thêm sách nhanh (Tự sinh ID và dùng ảnh mặc định)
    public Book(String title, String author, String content) {
        this.id = java.util.UUID.randomUUID().toString();
        this.title = title;
        this.author = author;
        this.content = content;
        this.coverResourceId = R.drawable.ic_app_logo;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getContent() { return content; }
    public int getCoverResourceId() { return coverResourceId; }
}