package com.example.myaianchorjava.network.request;

import com.squareup.moshi.Json;

import java.util.List;

public class CreateVideoRequest {

    @Json(name = "article_ids")
    private List<Long> articleIds;

    public CreateVideoRequest(List<Long> articleIds) {
        this.articleIds = articleIds;
    }

    public List<Long> getArticleIds() {
        return articleIds;
    }

    public void setArticleIds(List<Long> articleIds) {
        this.articleIds = articleIds;
    }
}
