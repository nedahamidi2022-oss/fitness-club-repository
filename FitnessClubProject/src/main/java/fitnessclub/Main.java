package fitnessclub;

import fitnessclub.entities.*;
import fitnessclub.repositories.*;
import fitnessclub.factory.*;
import fitnessclub.builder.*;

import java.util.*; // for List and ArrayList

public class Main {

    public static void main(String[] args) {

        // --- Existing code ---
        Member member = new Member(1, "Neda");

        FitnessClass yoga = ClassFactory.createClass("yoga");

        Booking booking = new BookingBuilder()
                .setMember(member)
                .setFitnessClass(yoga)
                .setDate("2026-02-01")
                .build();

        MemberRepository repo = new MemberRepository();
        repo.add(member);

        System.out.println("Booking for " + booking.getFitnessClass().getType());

        // --- New code: member list and filtering ---
        Member member2 = new Member(2, "Ali");
        Member member3 = new Member(3, "Nashit");

        List<Member> members = new ArrayList<>();
        members.add(member);
        members.add(member2);
        members.add(member3);

        System.out.println("\nMembers whose name starts with 'N':");
        members.stream()
               .filter(m -> m.getName().startsWith("N"))
               .forEach(m -> System.out.println(m.getName()));
        
        // Optional: print total members
        System.out.println("\nTotal members: " + members.size());
    }
}
