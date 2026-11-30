package com.pji2918.springdeveloper.controller;

import com.pji2918.springdeveloper.dto.ArticleViewResponse;
import com.pji2918.springdeveloper.service.BlogService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
@RequiredArgsConstructor
public class BlogViewController {
    private final BlogService blogService;

    @GetMapping("/articles")
    public String getArticles(Model model) {
        model.addAttribute("articles", ArticleViewResponse.from(blogService.findAll()));
        return "articleList";
    }

    @GetMapping("/articles/{id}")
    public String getArticle(Model model, @PathVariable Long id, HttpServletResponse response) {
        try {
            model.addAttribute("article", new ArticleViewResponse(blogService.findById(id)));
        } catch (NullPointerException e) {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            return "error";
        }
        return "articleView";
    }
}
