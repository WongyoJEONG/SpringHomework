package net.datasa.web3_1.controller;

//데이터 관련 로직은 별도의 컨트롤러가 좋음.

import jakarta.servlet.http.HttpSession;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import net.datasa.web3_1.dto.MemberDTO;
import net.datasa.web3_1.service.MemberService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
@Data
@Slf4j
public class MemberController {
    private final MemberService memberService;

    @PostMapping("/join")
    public String join(@ModelAttribute MemberDTO memberDTO) {
        log.info("회원가입 요청 데이터: {}", memberDTO);

        // 1. 서비스로 보내서 DB 저장
       memberService.join(memberDTO);

        // 2. 가입 끝나면 로그인 페이지로 '이동(redirect)'
        // redirect는 새롭게 출발??
        return "redirect:/login";
    }

    // ... 기존 코드 ...

    /**
     * 로그인 처리 (POST)
     */
    @PostMapping("/login")
    public String login(@ModelAttribute MemberDTO memberDTO, HttpSession session) {
        // 1. 서비스에게 로그인 검사 요청
        MemberDTO result = memberService.login(memberDTO);

        if (result != null) {
            // 2. 로그인 성공! -> 세션(Session)에 로그인 정보 저장
            // "loginId"라는 이름표로 아이디를 저장
            session.setAttribute("loginId", result.getUserId());
            // "userName"이라는 이름표로 사용자 이름을 저장 (환영 메시지용)
            session.setAttribute("userName", result.getUserName());

            log.info("로그인 성공: {}", result.getUserId());
            return "redirect:/"; // 메인 페이지로 이동
        } else {
            // 3. 로그인 실패 -> 다시 로그인 페이지로
            log.info("로그인 실패");
            return "redirect:/login";
        }
    }

    /**
     * 로그아웃 처리 (GET)
     */
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        // 세션에 담긴 모든 정보 삭제 (로그아웃)
        session.invalidate();
        log.info("로그아웃 성공");
        return "redirect:/"; // 메인 페이지로 이동
    }


}
