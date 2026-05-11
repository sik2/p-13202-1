package com.springtest2.domain.article.service;

import com.springtest2.domain.article.DataNotFoundException;
import com.springtest2.domain.article.entity.Article;
import com.springtest2.domain.article.repository.ArticleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ArticleService {
    @Autowired
    ArticleRepository articleRepository;

    public void write(String title, String content) {
        Article article = new Article();
        article.setTitle(title);
        article.setContent(content);
        articleRepository.save(article);
    }

    public long count() {
        return  articleRepository.count();
    }

    public List<Article> getArticleList() {
        return articleRepository.findAll(Sort.by(Sort.Direction.DESC, "id"));
    }

    public Article getArticle(int id) {
        Optional<Article> article = articleRepository.findById(id);
        if(article.isPresent()){
            return article.get();
        }else{
            throw new DataNotFoundException("Article not found with id: " + id);
        }
    }

    public void deleteArticle(int id) {
        articleRepository.deleteById(id);
    }
    //jpaRepository의 save 함수는 대상 Entity가 아예 새로 만들어지는 Entity인지,
    // 기존에 영속성 컨텍스트에 의해 관리되던 Entity인지 구분하여
    //새로 만들어 진다면 Persist 영속성 진행을
    //기존에 관리되던 Entity면 merge를 진행한다.
    public void modify(int id, String title, String content) {
        Article article = getArticle(id);
        article.setTitle(title);
        article.setContent(content);
        articleRepository.save(article);
    }
}
