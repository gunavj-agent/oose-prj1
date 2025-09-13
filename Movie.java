public class Movie {

    public enum PriceCode {
        REGULAR(0),
        NEW_RELEASE(1),
        CHILDRENS(2);
        
        private final int code;
        
        PriceCode(int code) {
            this.code = code;
        }
        
        public int getCode() {
            return code;
        }
    }
    
    // Legacy constants for backward compatibility
    public static final int CHILDRENS   = 2;
    public static final int REGULAR     = 0;
    public static final int NEW_RELEASE = 1;
    
    private String title;
    private PriceCode priceCode;
    
    public Movie(String title, int priceCode) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be null or empty");
        }
        this.title = title;
        setPriceCode(priceCode);
    }
    
    public int getPriceCode() {
        return priceCode.getCode();
    }
    
    public PriceCode getPriceCodeEnum() {
        return priceCode;
    }
    
    public void setPriceCode(int code) {
        this.priceCode = PriceCode.values()[code];
        if (code < 0 || code >= PriceCode.values().length) {
            throw new IllegalArgumentException("Invalid price code: " + code);
        }
    }
    
    public String getTitle() {
        return title;
    }

}