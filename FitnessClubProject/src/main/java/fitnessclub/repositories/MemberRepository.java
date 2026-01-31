package fitnessclub.repositories;

import fitnessclub.entities.Member;

public class MemberRepository implements Repository<Member> {

    @Override
    public void add(Member member) {
        System.out.println("Member added: " + member.getName());
    }

    @Override
    public void remove(Member member) {
        System.out.println("Member removed: " + member.getName());
    }

    @Override
    public Member findById(int id) {
        // You can implement this later
        return null;
    }
}
