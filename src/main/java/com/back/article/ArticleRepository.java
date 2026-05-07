package com.back.article;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ArticleRepository extends JpaRepository<Article, Integer> {
    // JpaRepository<엔티티 타입, PK 타입>
    // Article의 PK인 id가 Integer 타입이므로 Integer 지정

    // 1차에서는 추가 메서드 없이 JpaRepository 기본 메서드만 사용:
    // findAll()    → 전체 조회  → SELECT * FROM article
    // findById(id) → 단건 조회  → SELECT * FROM article WHERE id = ?
    // save(article)→ 저장       → INSERT / UPDATE

    // ▼ 새로 추가: 검색 기능
    @Query("select "
            + "distinct A "
            // distinct: 제목+내용 둘 다 검색어를 포함하면 같은 글이 중복으로 나올 수 있어서 제거
            + "from Article A "
            // Article: 엔티티 클래스명 (테이블명 article이 아님), A는 별칭
            + "left outer join SiteUser U on A.author=U "
            // LEFT OUTER JOIN을 사용하는 이유:
            // 1차에서 author 필드 없이 저장된 게시글들은 author_id = NULL 상태
            // (STEP 11에서 author 컬럼 추가 시 기존 게시글은 NULL로 채워짐)
            // INNER JOIN을 쓰면 author_id = NULL인 게시글이 결과에서 제외됨
            // LEFT OUTER JOIN을 써야 author가 없는 기존 게시글도 검색 결과에 포함됨
            // A.author=U: Article의 author 필드(SiteUser 타입)와 U를 연결
            + "where "
            + "   A.title like %:keyword% "
            // A.title: Article 엔티티의 title 필드 (컬럼명 title이 아님)
            + "   or A.content like %:keyword% "
            + "   or U.username like %:keyword% ")
    // 제목 또는 내용 또는 작성자명에 검색어가 포함된 게시글 조회
    List<Article> findAllByKeyword(@Param("keyword") String keyword);
    // @Param("keyword"): 쿼리의 :keyword 자리에 이 파라미터 값을 바인딩
    // 예) keyword = "스프링" → LIKE %스프링% 로 실행됨
}
