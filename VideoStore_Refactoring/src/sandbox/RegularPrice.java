package sandbox;

public class RegularPrice extends Price {


    @Override
    public double getRentalAmount(int daysRented) {
        double thisAmount = 2;
        if (daysRented > 2)
            thisAmount += (daysRented - 2) * 1.5;
        return thisAmount;
    }


    @Override
    public int getFrequentRentalPoints(int daysRented) {
        return 1;
    }
}
