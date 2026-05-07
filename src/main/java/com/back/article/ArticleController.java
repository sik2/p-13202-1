package com.back.article;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@Controller
@RequestMapping("/article")
public class ArticleController {
    private final ArticleService articleService;

    @GetMapping("/list")
    public String list(Model model) {
        List<Article> articleList = articleService.findAll();
        model.addAttribute(articleList);
        return "article_list";
    }

    @GetMapping("/create")
    public String create() {
        return "article_create";
    }

    @GetMapping("/modify/{id}")
    public String modify(Model model, @PathVariable int id) {
        Article article = articleService.findById(id);
        model.addAttribute(article);
        return "article_modify";
    }

    @GetMapping("/detail/{id}")
    public String detail(Model model, @PathVariable int id) {
        Article article = articleService.findById(id);
        model.addAttribute(article);
        return "article_detail";
    }

    @PostMapping("/create")
    public String createArticle(@RequestParam String title, @RequestParam String content) {
        Article article = new Article();
        article.setTitle(title);
        article.setContent(content);
        articleService.save(article);

        return "redirect:/article/list";
    }

    @PostMapping("/modify/{id}")
    public String modifyArticle(@PathVariable int id, @RequestParam String title, @RequestParam String content) {
        articleService.modify(articleService.findById(id), title, content);
        return "redirect:/article/detail/{id}";
    }

    @PostMapping("/delete/{id}")
    public String deleteArticle(@PathVariable int id) {
        articleService.delete(id);
        return "redirect:/article/list";
    }
}
