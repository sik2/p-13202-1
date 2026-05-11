package com.spring_mission_v2.global.initData;

import com.spring_mission_v2.article.service.ArticleService;
import com.spring_mission_v2.member.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class BaseInitData {


    private final ArticleService articleService;
    private final MemberService memberService;

    @Bean
    ApplicationRunner initApplicationRunner() {
        return args -> {
            if (memberService.count() > 0) return;
            memberService.register("hate", "1234", "나쁜사람");
            memberService.register("sexy", "1234", "섹시가이");
            memberService.register("elon", "1234", "머스크");

        };
    }
}
