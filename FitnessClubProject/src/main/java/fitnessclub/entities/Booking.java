package fitnessclub.entities;

public class Booking {

    private Member member;
    private FitnessClass fitnessClass;
    private String date;

    public Booking(Member member, FitnessClass fitnessClass, String date) {
        this.member = member;
        this.fitnessClass = fitnessClass;
        this.date = date;
    }

    public Member getMember() {
        return member;
    }

    public FitnessClass getFitnessClass() {
        return fitnessClass;
    }

    public String getDate() {
        return date;
    }
}
