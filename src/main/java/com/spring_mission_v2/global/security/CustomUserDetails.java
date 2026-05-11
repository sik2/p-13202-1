package com.spring_mission_v2.global.security;

import com.spring_mission_v2.member.entity.Member;
import lombok.Getter;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;

import java.util.List;

@Getter
public class CustomUserDetails extends User {

    private final Member member;

    public CustomUserDetails(Member member) {
        super(member.getUsername(),
                member.getPassword(),
                List.of(new SimpleGrantedAuthority(member.getRole())));

        this.member = member;
    }

}
