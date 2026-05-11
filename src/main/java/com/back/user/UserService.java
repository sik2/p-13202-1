package com.back.user;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    // SecurityConfig에 @Bean으로 등록한 BCryptPasswordEncoder가 자동 주입됨

    // 회원가입
    public SiteUser create(String username, String nickname, String password) {
        SiteUser user = new SiteUser();
        user.setUsername(username);
        user.setNickname(nickname);
        user.setPassword(passwordEncoder.encode(password));
        // encode(): 평문 비밀번호 "mypassword" → "$2a$10$..." (BCrypt 암호화)

        userRepository.save(user);
        return user;
    }

    // username으로 사용자 조회 (ArticleController에서 로그인 사용자 정보 가져올 때 사용)
    public SiteUser getUser(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("사용자를 찾을 수 없습니다."));
    }
}
