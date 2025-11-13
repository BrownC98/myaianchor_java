package com.example.myaianchorjava.data;

import com.squareup.moshi.Json;

import java.time.Instant;

/**
 * 개별 기사 데이터
 */
public class Article {
    private Long id;
    private String title;
    private String summary;
    private String content;
    private String source;
    private String url;

    @Json(name = "published_at")
    private Instant publishedAt;

    @Json(name = "saved_at")  // JSON 필드명은 saved_at
    private Instant savedAt;

    // 기본 생성자
    public Article() {
    }

    // 전체 생성자
    public Article(Long id, String title, String summary, String content,
                   String source, String url, Instant publishedAt, Instant savedAt) {
        this.id = id;
        this.title = title;
        this.summary = summary;
        this.content = content;
        this.source = source;
        this.url = url;
        this.publishedAt = publishedAt;
        this.savedAt = savedAt;
    }

    // Getters
    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getSummary() {
        return summary;
    }

    public String getContent() {
        return content;
    }

    public String getSource() {
        return source;
    }

    public String getUrl() {
        return url;
    }

    public Instant getPublishedAt() {
        return publishedAt;
    }

    public Instant getSavedAt() {
        return savedAt;
    }

    // Setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public void setPublishedAt(Instant publishedAt) {
        this.publishedAt = publishedAt;
    }

    public void setSavedAt(Instant savedAt) {
        this.savedAt = savedAt;
    }

    @Override
    public String toString() {
        return "Article{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", source='" + source + '\'' +
                ", publishedAt=" + publishedAt +
                '}';
    }
}
