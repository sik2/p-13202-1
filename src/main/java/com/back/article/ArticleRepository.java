package com.back.article;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ArticleRepository extends JpaRepository<Article, Integer> {
    @Query("""
            select a
            from Article a
            left join a.author author
            where lower(a.title) like lower(concat('%', :keyword, '%'))
               or lower(a.content) like lower(concat('%', :keyword, '%'))
               or lower(author.username) like lower(concat('%', :keyword, '%'))
            """)
    List<Article> search(@Param("keyword") String keyword);
}
