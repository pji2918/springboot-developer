package com.pji2918.springdeveloper.dto;

import com.pji2918.springdeveloper.dao.Article;

import java.util.List;

public record ArticleViewResponse(Long id, String title, String content) {
    public ArticleViewResponse(Article article) {
        this(article.getId(), article.getTitle(), article.getContent());
    }

    public static List<ArticleViewResponse> from(List<Article> articles) {
        return articles.stream().map(ArticleViewResponse::new).toList();
    }
}
