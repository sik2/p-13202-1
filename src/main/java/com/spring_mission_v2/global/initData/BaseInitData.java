package com.spring_mission_v2.global.initData;

import com.spring_mission_v2.article.service.ArticleService;
import com.spring_mission_v2.member.entity.Member;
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

            Member member1 = memberService.findByUsername("hate").orElseThrow();
            Member member2 = memberService.findByUsername("sexy").orElseThrow();
            Member member3 = memberService.findByUsername("elon").orElseThrow();

            if (articleService.count() > 0) return;

            articleService.create("설마했던 니가 나를 떠나버렸어", "이정현", member1);
            articleService.create("아귀한테는 밑에서 한장 나는 위에서한장 동작그만", "고니", member2);
            articleService.create("저는 화성에 갈겁니다.", "일론머스크", member3);


        };
    }
}
