package com.back.article;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ArticleForm {

    @NotEmpty(message = "제목을 입력해주세요.")
    // @NotEmpty: null이거나 빈 문자열("")이면 에러 발생 → BindingResult에 에러 추가
    @Size(max = 200, message = "제목은 200자 이내로 입력해주세요.")
    private String title;

    @NotEmpty(message = "내용을 입력해주세요.")
    private String content;
}
