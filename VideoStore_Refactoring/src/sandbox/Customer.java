package sandbox;

import java.util.Vector;

public class Customer
{
	private String			_name;
	private Vector<Rental>	_rentals	= new Vector<Rental>();

	public Customer(String _name)
	{
		this._name = _name;
	}

	public void addRental(Rental arg)
	{
		_rentals.addElement(arg);
	}

	public String getName()
	{
		return _name;
	}

	public String statement()
	{

		// header
		String result = "Rental Record for " + getName() + "\n";
		
		for (Rental each: _rentals)
		{
            // show figures for this rental
			result += "\t" + each.getMovie().getTitle() + "\t" + each.getMovie().getPrice().getRentalAmount(each.getDaysRented()) + "\n";
		}

		// add footer lines
		result += "Amount owed is " + getTotalAmount() + "\n";
		result += "You earned " + getTotalFrequentRenterPoints() + " frequent renter points";
		return result;
	}


    public double getTotalAmount() {
        double totalAmount = 0;
        for (Rental each : _rentals) {
            totalAmount += each.getMovie().getPrice().getRentalAmount(each.getDaysRented());
        }
        return totalAmount;
    }


    public int getTotalFrequentRenterPoints() {
        int frequentRenterPoints = 0;
        for (Rental each : _rentals) {
            frequentRenterPoints += each.getMovie().getPrice().getFrequentRentalPoints(each.getDaysRented());
        }
        return frequentRenterPoints;
    }

    public String htmlStatement() {
        // HTML Header
        String result = "<H1>Rental Record for <EM>" + getName() + "</EM></H1><P>\n";

        // Body (loop)
        for (Rental each : _rentals) {
            // Show figures for this rental
            result += each.getMovie().getTitle() + ": " + each.getMovie().getPrice().getRentalAmount(each.getDaysRented()) + "<BR>\n";
        }

        // HTML Footer
        result += "<P>Amount owed is <EM>" + getTotalAmount() + "</EM><P>\n";
        result += "You earned <EM>" + getTotalFrequentRenterPoints() + "</EM> frequent renter points<P>";
        return result;
    }


}
