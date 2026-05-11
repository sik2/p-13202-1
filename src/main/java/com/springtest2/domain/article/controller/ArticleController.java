package com.springtest2.domain.article.controller;


import com.springtest2.domain.article.entity.Article;
import com.springtest2.domain.article.service.ArticleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/article")
@RequiredArgsConstructor
public class ArticleController {
    private final ArticleService articleService;

    @GetMapping("/list")
    public String list(Model model){
        List<Article> articleList = articleService.getArticleList();
        model.addAttribute(articleList);
        return "article/article_list";
    }

    @GetMapping("/create")
    public String create(Model model){
        model.addAttribute("isModifyMode", false);
        return "article/article_write_form";
    }

    @GetMapping("/detail/{id}")
    public String detail(
            Model model,
            @PathVariable("id") int id
            ){
        Article article = articleService.getArticle(id);
        model.addAttribute(article);
        return "article/article_detail";
    }

    @GetMapping("/delete/{id}")
    public String delete(
            @PathVariable("id") int id
    ){
        articleService.deleteArticle(id);
        return "redirect:/article/list";
    }

    @GetMapping("/modify/{id}")
    public String modify(
            Model model,
            @PathVariable("id") int id
    ){
        Article article = articleService.getArticle(id);
        model.addAttribute("article", article);
        model.addAttribute("isModifyMode", true);
        return "article/article_write_form";
    }



    @PostMapping("/create")
    public String create(
            @RequestParam(value = "title")
            String title,
            @RequestParam(value = "content")
            String content
    ){
        articleService.write(title, content);
        return "redirect:/article/list";
    }

    @PostMapping("/modify/{id}")
    public String modify(
            @RequestParam(value = "title")
            String title,
            @RequestParam(value = "content")
            String content,
            @PathVariable("id") int id
    ){
        articleService.modify(id, title, content);
        return "redirect:/article/list";
    }


}
