// Code Smell : Data Class - Rental is just a data container with getters and no meaningful behavior
public class Rental {
    // Code Smell : Hungarian Notation - Using underscore prefixes is outdated naming convention
    private Movie _movie;
    private int   _daysRented;
    
    // Code Smell : Missing Validation - No input validation in constructor
    // Code Smell : Immutable Object Opportunity - Rental properties rarely change after creation
    public Rental(Movie movie, int daysRented) {
        _movie      = movie;      // No null check for movie
        _daysRented = daysRented; // No validation for negative or zero days
    }
    
    public int getDaysRented() {
        return _daysRented;
    }
    
    // Code Smell : Inappropriate Intimacy - Exposes internal Movie object directly
    public Movie getMovie() {
        return _movie;  // Returns direct reference, allows external modification
    }
    
    
}