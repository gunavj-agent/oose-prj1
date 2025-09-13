import java.util.Enumeration;
import java.util.Vector;

public class Customer {
    private String _name;

   // Code Smell: Legacy API Usage/Raw types - Using obsolete Vector instead of modern collections like ArrayList

    private Vector _rentals = new Vector();
    // Code Smell: Hungarian Notation - Prefix naming convention (_name, _movie, _daysRented)

    // Code Smell: Missing Validation - No input validation in constructors or setter methods

    public Customer (String name) {
        _name = name;
    }
    
    public void addRental(Rental arg) {
        _rentals.addElement(arg);
    }
    
    public String getName() {
        return _name;
    }
    
    // Code Smell: Long Method - method is 50+ lines doing multiple responsibilities

    public String statement() {
        
        // Code Smell : Primitive Obsession - Using int constants instead of enum for movie price codes

        double      totalAmount          = 0;
        int         frequentRenterPoints = 0;
        Enumeration rentals              = _rentals.elements();
        String      result               = "Rental Record for " + getName() + "\n";
        
        while (rentals.hasMoreElements()) {
            
            double thisAmount = 0;
            Rental each       = (Rental) rentals.nextElement();
            
      // Code Smell : Lack of Polymorphism - Switch statement could be replaced with polymorphic behavior

     /*  Code Smell : Message chain - each.getMovie().getPriceCode() - This is a classic message chain where we're calling a method on the result of another method call.
         each.getMovie().getTitle() - Another message chain going through the Rental to get to the Movie's title. */

         // Code Smell : Inappropriate Intimacy - Customer is too dependent on Movie's internal structure

         // Code Smell : Magic Numbers - Hard-coded values (2, 1.5, 3, etc.) scattered throughout pricing logic
            // determine amounts for each line
            switch (each.getMovie().getPriceCode()) {
                case Movie.REGULAR:
                // Code Smell : String Concatenation - Building result string with += instead of StringBuilder
                    thisAmount += 2;
                    if (each.getDaysRented() > 2) {
                        thisAmount += (each.getDaysRented() - 2) * 1.5;
                    }
                    break;
                case Movie.NEW_RELEASE:
                    thisAmount += each.getDaysRented() * 3;
                    break;
                case Movie.CHILDRENS:
                    thisAmount += 1.5;
                    if (each.getDaysRented() > 3) {
                        thisAmount += (each.getDaysRented() - 3) * 1.5;
                    }
                    break;
            }
            
            // add frequent renter points
            frequentRenterPoints++;
        
       // Code Smell : Switch Statement Smell Extension - This conditional logic is part of the broader problem where Customer is making decisions based on Movie types, which should be the Movie's responsibility
            // Code Smell : Feature Envy - Customer.statement() extensively uses Movie and Rental data
            // add bonus for a two day new release rental
            if ((each.getMovie().getPriceCode() == Movie.NEW_RELEASE) &&
                (each.getDaysRented() > 1)) {
                    frequentRenterPoints++;
            }
            
            // show figures for this rental
            result += "\t" + each.getMovie().getTitle() +
                      "\t" + String.valueOf(thisAmount) + "\n";
            totalAmount += thisAmount;
        }
        
        // add footer lines
        result += "Amount owed is " + String.valueOf(totalAmount) + "\n";
        result += "You earned " + String.valueOf(frequentRenterPoints) +
                  " frequent renter points";
        return result;
    }
}