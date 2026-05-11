package com.example.board;

import com.example.board.entity.SiteUser;
import com.example.board.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
@RequiredArgsConstructor
public class GlobalControllerAdvice {

    private final UserService userService;

    @ModelAttribute
    public void addNickname(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated()
                && !auth.getName().equals("anonymousUser")) {
            try {
                SiteUser user = userService.findByUsername(auth.getName());
                model.addAttribute("nickname", user.getNickname());
            } catch (Exception e) {
                // 유저를 찾을 수 없으면 비로그인 상태로 처리
            }
        }
    }
}