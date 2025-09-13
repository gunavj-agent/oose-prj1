import java.util.ArrayList;
import java.util.List;

public class Customer {
    private String name;
    private List<Rental> rentals = new ArrayList<>();
    private int frequentRenterPoints = 0;
    
    public Customer(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        this.name = name;
    }
    
    public void addRental(Rental rental) {
        rentals.add(rental);
        frequentRenterPoints += rental.getFrequentRenterPoints();
    }
    
    public String getName() {
        return name;
    }
    
    public List<Rental> getRentals() {
        return new ArrayList<>(rentals);
    }
    public String statement() {
        StringBuilder result = new StringBuilder();
        result.append("Rental Record for ").append(getName()).append("\n");
        
        for (Rental rental : rentals) {
            result.append("\t").append(rental.getMovie().getTitle())
                  .append("\t").append(rental.getCharge()).append("\n");
        }
        
        result.append("Amount owed is ").append(getTotalAmount()).append("\n");
        result.append("You earned ").append(getFrequentRenterPoints())
              .append(" frequent renter points");
        return result.toString();
    }
    
    public double getTotalAmount() {
        return rentals.stream()
                     .mapToDouble(Rental::getCharge)
                     .sum();
    }
    
    public int getFrequentRenterPoints() {
        return frequentRenterPoints;
    }

}