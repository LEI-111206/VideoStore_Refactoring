package sandbox;

public class ChildrensPrice extends Price {

    @Override
    public double getRentalAmount(int daysRented) {
        double thisAmount = 1.5;
        if (daysRented > 3)
            thisAmount += (daysRented - 3) * 1.5;
        return thisAmount;
    }

    @Override
    public int getFrequentRentalPoints(int daysRented) {
        return 1;
    }
}
