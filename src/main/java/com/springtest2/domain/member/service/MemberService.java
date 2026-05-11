package com.springtest2.domain.member.service;

import com.springtest2.domain.member.enttity.Member;
import com.springtest2.domain.member.repository.MemberRepository;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@RequiredArgsConstructor
@Service
public class MemberService {
    private final MemberRepository memberRepository;

    public long count(){
        return memberRepository.count();
    }


    public Member create(String username, String password, String email){
        BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        Member member = new Member(username, passwordEncoder.encode(password), email);
        return  this.memberRepository.save(member);
    }

    public Optional<Member> findByUsername(@Size(min=3, max= 25) @NotBlank(message = "유저 ID는 필수 항목입니다.") String username) {
        return memberRepository.findByUsername(username);

    }
}
