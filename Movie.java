// Code Smell : Data Class - Movie is just a data container with getters/setters and no meaningful behavior
public class Movie {

    // Code Smell : Primitive Obsession - Using primitive int constants instead of type-safe enums
    // Code Smell : Magic Numbers - Hard-coded constant values without clear business meaning
    public static final int CHILDRENS   = 2;
    public static final int REGULAR     = 0;
    public static final int NEW_RELEASE = 1;
    
    // Code Smell : Hungarian Notation - Using underscore prefixes is outdated naming convention
    private String _title;
    private int    _priceCode;
    
    // Code Smell : Missing Validation - No input validation in constructor
    // Code Smell : Immutable Object Opportunity - Movie properties rarely change, could be immutable
    public Movie(String title, int priceCode) {
        _title = title;      // No null/empty check
        _priceCode = priceCode; // No validation of valid price codes (0, 1, 2)
    }
    
    public int getPriceCode() {
        return _priceCode;
    }
    
    // Code Smell : Missing Encapsulation / Unsafe Setter - No validation, can set invalid values
    // Code Smell : Inappropriate Parameter Name - 'arg' is not descriptive
    public void setPriceCode(int arg) {
        _priceCode = arg;  // Can accept invalid values like -1, 999, etc.
    }
    
    public String getTitle() {
        return _title;
    }

}