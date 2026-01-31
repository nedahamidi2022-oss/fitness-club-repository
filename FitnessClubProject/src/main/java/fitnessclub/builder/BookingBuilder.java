package fitnessclub.builder;

import fitnessclub.entities.*;

public class BookingBuilder {

    private Member member;
    private FitnessClass fitnessClass;
    private String date;

    public BookingBuilder setMember(Member member) {
        this.member = member;
        return this;
    }

    public BookingBuilder setFitnessClass(FitnessClass fitnessClass) {
        this.fitnessClass = fitnessClass;
        return this;
    }

    public BookingBuilder setDate(String date) {
        this.date = date;
        return this;
    }

    public Booking build() {
        return new Booking(member, fitnessClass, date);
    }
}
