package com.back.article;

import com.back.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RequiredArgsConstructor
@Controller
@RequestMapping("/article")
public class ArticleController {
    private final ArticleService articleService;
    private final UserService userService;

    @GetMapping("/list")
    public String list(Model model, @RequestParam(value = "keyword", required = false) String keyword) {
        List<Article> articleList = articleService.search(keyword);
        model.addAttribute(articleList);
        model.addAttribute("keyword", keyword);
        return "article_list";
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/create")
    public String create() {
        return "article_create";
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/modify/{id}")
    public String modify(Model model, @PathVariable int id, Principal principal) {
        Article article = articleService.findById(id);
        validateAuthor(article, principal);
        model.addAttribute(article);
        return "article_modify";
    }

    @GetMapping("/detail/{id}")
    public String detail(Model model, @PathVariable int id, Principal principal) {
        Article article = articleService.findById(id);
        model.addAttribute(article);
        model.addAttribute("isOwner", isAuthor(article, principal));
        return "article_detail";
    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping("/create")
    public String createArticle(@RequestParam String title, @RequestParam String content, Principal principal) {
        Article article = new Article();
        article.setTitle(title);
        article.setContent(content);
        article.setAuthor(userService.getUser(principal.getName()));
        articleService.save(article);

        return "redirect:/article/list";
    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping("/modify/{id}")
    public String modifyArticle(@PathVariable int id, @RequestParam String title, @RequestParam String content, Principal principal) {
        Article article = articleService.findById(id);
        validateAuthor(article, principal);
        articleService.modify(article, title, content);
        return "redirect:/article/detail/{id}";
    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping("/delete/{id}")
    public String deleteArticle(@PathVariable int id, Principal principal) {
        Article article = articleService.findById(id);
        validateAuthor(article, principal);
        articleService.delete(id);
        return "redirect:/article/list";
    }

    private void validateAuthor(Article article, Principal principal) {
        if (!isAuthor(article, principal)) {
            throw new AccessDeniedException("수정/삭제 권한이 없습니다.");
        }
    }

    private boolean isAuthor(Article article, Principal principal) {
        return principal != null
                && article.getAuthor() != null
                && principal.getName().equals(article.getAuthor().getUsername());
    }
}
