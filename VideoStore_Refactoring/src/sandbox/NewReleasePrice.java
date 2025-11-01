package sandbox;

public class NewReleasePrice extends Price {

    @Override
    public double getRentalAmount(int daysRented) {
        return daysRented * 3;
    }

    // Este é o único que dá 2 pontos
    @Override
    public int getFrequentRentalPoints(int daysRented) {
        if (daysRented > 1) {
            return 2;
        } else {
            return 1;
        }
    }
}
