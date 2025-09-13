public class Rental {
    private final Movie movie;
    private final int daysRented;
    
    public Rental(Movie movie, int daysRented) {
        if (movie == null) {
            throw new IllegalArgumentException("Movie cannot be null");
        }
        if (daysRented <= 0) {
            throw new IllegalArgumentException("Days rented must be positive");
        }
        this.movie = movie;
        this.daysRented = daysRented;
    }
    
    public int getDaysRented() {
        return daysRented;
    }
    
    public Movie getMovie() {
        return movie;
    }
    
    public double getCharge() {
        switch (movie.getPriceCode()) {
            case Movie.REGULAR:
                double amount = 2;
                if (daysRented > 2) {
                    amount += (daysRented - 2) * 1.5;
                }
                return amount;
            case Movie.NEW_RELEASE:
                return daysRented * 3;
            case Movie.CHILDRENS:
                amount = 1.5;
                if (daysRented > 3) {
                    amount += (daysRented - 3) * 1.5;
                }
                return amount;
        }
        throw new IllegalStateException("Invalid price code");
    }
    
    public int getFrequentRenterPoints() {
        int points = 1;
        if (movie.getPriceCode() == Movie.NEW_RELEASE && daysRented > 1) {
            points++;
        }
        return points;
    }
    
    
}