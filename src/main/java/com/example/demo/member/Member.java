package com.example.demo.member;

public class Member {
    private Long id;       // 회원 번호
    private String name;   // 회원 이름
    private String major;

    // 생성자 (객체를 처음 만들 때 사용)
    public Member(Long id, String name, String major) {
        this.id = id; // 여기서 this를 쓴 이유 :
        this.name = name; // this:
        this.major = major;
    }

    // 데이터를 꺼내볼 수 있는 Getter 메서드
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getMajor() { return major; }
}