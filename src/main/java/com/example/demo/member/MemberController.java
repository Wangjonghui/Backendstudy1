package com.example.demo.member;

import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
public class MemberController {



    private final MemberService memberService;

    // 주방장(Service)을 고용하는 과정 (스프링의 핵심인 '의존성 주입(DI)' 개념)
    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    // 🔴 POST: 손님이 "새로운 회원을 등록해 주세요" 라고 요청할 때
    /*
    @PostMapping("/members")

    public Member createMember(@RequestParam String name, @RequestParam String major) {
        // 주방장에게 '회원 가입' 요리를 지시
        return memberService.join(name, major);
    }
    */
    @PostMapping("/members")
    public Member createMember(@RequestBody MemberRequest request) {
        // 주방장에게 '회원 가입' 요리를 지시
        return memberService.join(request.getName(), request.getMajor());
    }




    // 🟢 GET: 손님이 "지금까지 가입한 회원 목록 다 보여주세요" 라고 요청할 때
    @GetMapping("/members")
    public List<Member> getMembers() {
        // 주방장에게 '전체 회원 조회' 요리를 지시
        return memberService.findAllMembers();
    }
}


