package com.back;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {

    @GetMapping("/")
    public String index() {
        return "redirect:/article/list";
        // http://localhost:8080/ 접속 시 → http://localhost:8080/article/list 로 자동 이동
    }
}
