package com.pji2918.springdeveloper.controller;

import com.pji2918.springdeveloper.dto.ArticleViewResponse;
import com.pji2918.springdeveloper.service.BlogService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class BlogViewController {
    private final BlogService blogService;

    @GetMapping("/articles")
    public String blog(Model model) {
        List<ArticleViewResponse> articles = ArticleViewResponse.from(blogService.findAll());

        model.addAttribute("articles", articles);
        return "articleList";
    }

    @GetMapping("/articles/{id}")
    public String getArticle(Model model, @PathVariable Long id) {
        return "";
    }
}
