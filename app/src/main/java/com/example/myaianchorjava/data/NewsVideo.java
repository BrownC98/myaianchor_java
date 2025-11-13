package com.example.myaianchorjava.data;

import com.example.myaianchorjava.network.response.CommonErrorResponse;
import com.squareup.moshi.Json;

import java.time.Instant;
import java.util.List;

public class NewsVideo {
    private Long id;
    @Json(name = "article_ids")
    private List<Long> articleIds;
    private String title;
    private String status;

    @Json(name = "requested_at")
    private Instant requestedAt;

    @Json(name = "completed_at")
    private Instant completedAt;

    @Json(name = "thumbnail_url")
    private String thumbnailUrl;

    private String VideoUrl;

    private CommonErrorResponse failure;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public List<Long> getArticleIds() {
        return articleIds;
    }

    public void setArticleIds(List<Long> articleIds) {
        this.articleIds = articleIds;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Instant getRequestedAt() {
        return requestedAt;
    }

    public void setRequestedAt(Instant requestedAt) {
        this.requestedAt = requestedAt;
    }

    public Instant getCompletedAt() {
        return completedAt;
    }

    public void setCompletedAt(Instant completedAt) {
        this.completedAt = completedAt;
    }

    public String getThumbnailUrl() {
        return thumbnailUrl;
    }

    public void setThumbnailUrl(String thumbnailUrl) {
        this.thumbnailUrl = thumbnailUrl;
    }

    public CommonErrorResponse getFailure() {
        return failure;
    }

    public void setFailure(CommonErrorResponse failure) {
        this.failure = failure;
    }
}
