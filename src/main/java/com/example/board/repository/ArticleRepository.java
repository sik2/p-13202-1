package com.example.board.repository;

import com.example.board.entity.Article;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ArticleRepository extends JpaRepository<Article, Long>{

    List<Article> findAllByOrderByCreatedAtDesc();

    @Query("select distinct A "
            + "from Article A "
            + "left outer join SiteUser U on A.author = U "
            + "where "
            + "A.title like %:keyword% "
            + "or A.content like %:keyword% "
            + "or U.nickname like %:keyword%")
    List<Article> findAllByKeyword(@Param("keyword") String keyword);
}