package com.spring_mission_v2.member.service;

import com.spring_mission_v2.member.entity.Member;
import com.spring_mission_v2.member.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MemberService {
    private final MemberRepository memberRepository;

    public void register(String username, String password, String nickname) {

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        Member member = new Member(username, encoder.encode(password), nickname, "USER");

        memberRepository.save(member);
    }


    public Optional<Member> findByUsername(String username) {
        return memberRepository.findByUsername(username);
    }
}
