package sandbox;

public class Price {

    public enum Code {REGULAR, CHILDRENS, NEW_RELEASE};

    private Code _code;

    public Price(Code code) {
       _code = code;
    }

    public Code getCode() {
        return _code;
    }

    public double getRentalAmount(int daysRented){

        double thisAmount = 0;

        switch (_code) {
            case REGULAR:
                thisAmount += 2;
                if (daysRented > 2)
                    thisAmount += (daysRented - 2) * 1.5;
                break;
            case NEW_RELEASE:
                thisAmount += daysRented * 3;
                break;
            case CHILDRENS:
                thisAmount += 1.5;
                if (daysRented > 3)
                    thisAmount += (daysRented - 3) * 1.5;
                break;
        }
        return thisAmount;
    }


    public int getFrequentRentalPoints(int daysRented) {

        // add bonus for a two day new release rental
        if ((_code == Code.NEW_RELEASE) && daysRented > 1) {
            return 2;
        } else {
            return 1;
        }
    }


}
