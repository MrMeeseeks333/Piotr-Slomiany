package dao;

import model.Member;

import java.util.ArrayList;
import java.util.List;

public class MemberDAO {
    private final List<Member> members = new ArrayList<>();
    private int nextId = 1;

    public Member registerMember(String name, String email, String phone) {
        Member member = new Member(nextId++, name, email, phone);
        members.add(member);
        return member;
    }

    public Member findById(int memberId) {
        return members.stream()
                .filter(member -> member.getMemberId() == memberId)
                .findFirst()
                .orElse(null);
    }

    public List<Member> getAllMembers() {
        return members;
    }
}
