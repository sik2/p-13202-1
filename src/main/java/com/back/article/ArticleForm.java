package com.back.article;

import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ArticleForm {
    @NotEmpty(message = "제목을 입력해주세요.")
// @NotEmpty: null 또는 빈 문자열("")이면 검증 실패
    private String title;
    @NotEmpty(message = "내용을 입력해주세요.")
    private String content;
}
