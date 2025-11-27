package net.datasa.web3_1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {

    // 메인
    @GetMapping({"/", "/main"})
    public String main() {
        return "main";
    }

    // 회원가입
    @GetMapping("/join")
    public String join() {
        return "join"; }

    // 로그인
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    // 회원목록
    @GetMapping("/list")
    public String list() {
        return "list";
    }
}