plugins {
    java
    id("org.springframework.boot") version "4.0.6"
    id("io.spring.dependency-management") version "1.1.7"
}

group = "com.back"
version = "0.0.1-SNAPSHOT"
description = "p-13202-1"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

repositories {
    mavenCentral()
}

dependencies {
    // 웹 MVC: Controller, URL 매핑
    implementation("org.springframework.boot:spring-boot-starter-web")

    // JPA: 자바 객체로 DB를 다루는 ORM
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")

    // Thymeleaf: 서버에서 HTML을 동적으로 생성하는 템플릿 엔진
    implementation("org.springframework.boot:spring-boot-starter-thymeleaf")

    // Thymeleaf Layout Dialect: 공통 레이아웃(layout.html) 재사용
    implementation("nz.net.ultraq.thymeleaf:thymeleaf-layout-dialect")

    // Lombok: @Getter, @Setter 등 자동 생성 (코드 줄이기)
    compileOnly("org.projectlombok:lombok")
    annotationProcessor("org.projectlombok:lombok")

    // DevTools: 코드 수정 시 자동 재시작
    developmentOnly("org.springframework.boot:spring-boot-devtools")

    // MySQL Driver: MySQL 연결용 JDBC 드라이버
    runtimeOnly("com.mysql:mysql-connector-j")

    // Validation: @NotEmpty, @Size 등 입력값 검증 (제목 빈값 테스트에 필요)
    implementation("org.springframework.boot:spring-boot-starter-validation")

    // Spring Security: 로그인/로그아웃/인증 (2차에서 사용)
    implementation("org.springframework.boot:spring-boot-starter-security")

    // Thymeleaf Security: HTML에서 sec:authorize 등 보안 태그 사용 (2차에서 사용)
    implementation("org.thymeleaf.extras:thymeleaf-extras-springsecurity6:3.1. 1.RELEASE")

    // 테스트 프레임워크
    testImplementation("org.springframework.boot:spring-boot-starter-test")

    // Spring Boot 4.x: MockMvc, @AutoConfigureMockMvc 사용 시 필요
    testImplementation("org.springframework.boot:spring-boot-starter-webmvc-test")
    runtimeOnly("com.h2database:h2")

    // H2: 테스트 전용 인메모리 DB (테스트 실행 시에만 사용, 실제 앱에는 MySQL 사용)
    testRuntimeOnly("com.h2database:h2")
}

tasks.withType<Test> {
    useJUnitPlatform()
}
