package com.springtest2.global.jpa;

import jakarta.persistence.*;
import lombok.Getter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Getter
//데이터 생성및 변경시 자동으로 생성시간과 수정시간 기록을 위한 annotation
@EntityListeners(AuditingEntityListener.class)
@MappedSuperclass //@MappedSuperclass를 부모클래스가 가지는 컬럼을 자식들에게 공통적으로 상속가능
public class BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @CreatedDate
    private LocalDateTime createdDate;
    @LastModifiedDate
    private  LocalDateTime modifiedDate;
}
