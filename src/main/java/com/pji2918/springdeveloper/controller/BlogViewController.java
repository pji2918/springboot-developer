package com.pji2918.springdeveloper.controller;

import com.pji2918.springdeveloper.dto.ArticleViewResponse;
import com.pji2918.springdeveloper.service.BlogService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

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

    @GetMapping("/new-article")
    public String createArticle(Model model, @RequestParam(required = false) Long id) {
        if (id == null) {
            // 새로운 글 등록 요청
            model.addAttribute("article", new ArticleViewResponse());
        } else {
            // 기존 글 수정 요청
            ArticleViewResponse article = new ArticleViewResponse(blogService.findById(id));
            model.addAttribute("article", article);
        }

        return "newArticle";
    }
}
