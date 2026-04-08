package com.example.demo.member;

import com.example.demo.member.Member;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class MemberService {

    // DB 대신 데이터를 저장해둘 임시 메모리 저장소 (냉장고 역할)
    private final Map<Long, Member> store = new HashMap<>();
    private long sequence = 0L; // 회원 번호를 1씩 증가시키기 위한 변수

    // 1. 회원 가입 (POST 요청이 오면 실행될 요리)
    public Member join(String name, String major) {
        sequence++; // 번호 1 증가
        Member member = new Member(sequence, name, major); // 새로운 객체(식재료) 생성
        store.put(member.getId(), member); // 저장소(냉장고)에 보관
        return member; // 완성된 결과를 반환
    }

    // 2. 전체 회원 조회 (GET 요청이 오면 실행될 요리)
    public List<Member> findAllMembers() {
        return new ArrayList<>(store.values()); // 저장소에 있는 모든 회원을 꺼내서 반환
    }
}