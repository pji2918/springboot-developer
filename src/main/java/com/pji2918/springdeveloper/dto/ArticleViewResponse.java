package com.pji2918.springdeveloper.dto;

import com.pji2918.springdeveloper.dao.Article;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
public class ArticleViewResponse {
    private Long id;
    private String title;
    private String content;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public ArticleViewResponse(Article article) throws NullPointerException {
        if (article == null) {
            throw new NullPointerException("Article 객체가 null입니다.");
        }
        this(article.getId(), article.getTitle(), article.getContent(), article.getCreatedAt(), article.getUpdatedAt());
    }

    public static List<ArticleViewResponse> from(List<Article> articles) {
        return articles.stream().map(ArticleViewResponse::new).toList();
    }
}
