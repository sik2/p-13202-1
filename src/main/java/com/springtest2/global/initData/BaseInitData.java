package com.springtest2.global.initData;

import com.springtest2.domain.article.service.ArticleService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
@RequiredArgsConstructor
public class BaseInitData {
    private final ArticleService articleService;
    @Bean
    ApplicationRunner initApplicationRunner (){
        return args -> {
            if(articleService.count() > 0){
                return;
            }
            articleService.write("제목1", "내용1");
            articleService.write("제목2", "내용2");
            articleService.write("제목3", "내용3");
            System.out.println("초기데이터 주입완료!");
        };
    }
}
