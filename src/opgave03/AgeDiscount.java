package opgave03;

public class AgeDiscount implements Discount {
    private int birthYear;

    public AgeDiscount(int birthYear) {
        this.birthYear = birthYear;
    }

    @Override
    public double getDiscount(double price) {
        int currentYear = java.time.LocalDate.now().getYear();
        int age = currentYear - birthYear;
        return price * (age / 100.0);
    }
}
