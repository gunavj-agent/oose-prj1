public class TestMovieRental {
    public static void main(String[] args) {
        // Create movies
        Movie regular = new Movie("The Shawshank Redemption", Movie.REGULAR);
        Movie newRelease = new Movie("Avatar 2", Movie.NEW_RELEASE);
        Movie childrens = new Movie("Finding Nemo", Movie.CHILDRENS);
        
        // Create customer
        Customer customer = new Customer("John Doe");
        
        // Add rentals and show points accumulation
        System.out.println("Initial points: " + customer.getFrequentRenterPoints());
        
        customer.addRental(new Rental(regular, 3));
        System.out.println("After regular rental: " + customer.getFrequentRenterPoints());
        
        customer.addRental(new Rental(newRelease, 2));
        System.out.println("After new release rental: " + customer.getFrequentRenterPoints());
        
        customer.addRental(new Rental(childrens, 4));
        System.out.println("After children's rental: " + customer.getFrequentRenterPoints());
        
        // Print regular statement
        System.out.println("\n=== REGULAR STATEMENT ===");
        System.out.println(customer.statement());
        
        System.out.println("\n=== XML STATEMENT ===");
        // Print XML statement
        CustomerXMLStatement xmlStatement = new CustomerXMLStatement(customer);
        xmlStatement.printXmlStatement();
    }
}