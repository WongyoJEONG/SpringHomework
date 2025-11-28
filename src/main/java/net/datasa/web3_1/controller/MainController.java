package net.datasa.web3_1.controller;

import jakarta.servlet.http.HttpSession;
import net.datasa.web3_1.dto.MemberDTO;
import net.datasa.web3_1.service.MemberService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class MainController {

    private final MemberService memberService;

    public MainController(MemberService memberService) {
        this.memberService = memberService;
    }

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
    public String list(Model model, HttpSession session) {
        // 세션에 아이디가 있는지 확인
        String loginId = (String) session.getAttribute("loginId");

        if (loginId != null) {
            // 로그인 상태면 DB 목록 가져오기
            List<MemberDTO> memberList = memberService.selectAll();
            model.addAttribute("memberList", memberList);
        }
        // 로그인 안 했으면 아무것도 안 담고 그냥 페이지로 감
        return "list";
    }
}