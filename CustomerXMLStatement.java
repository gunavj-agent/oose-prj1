public class CustomerXMLStatement {
    private Customer customer;
    
    public CustomerXMLStatement(Customer customer) {
        this.customer = customer;
    }
    
    public String xmlStatement() {
        StringBuilder xml = new StringBuilder();
        xml.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
        xml.append("<statement>\n");
        xml.append("  <customer>").append(customer.getName()).append("</customer>\n");
        xml.append("  <rentals>\n");
        
        for (Rental rental : customer.getRentals()) {
            xml.append("    <rental>\n");
            xml.append("      <title>").append(rental.getMovie().getTitle()).append("</title>\n");
            xml.append("      <days>").append(rental.getDaysRented()).append("</days>\n");
            xml.append("      <charge>").append(rental.getCharge()).append("</charge>\n");
            xml.append("      <points>").append(rental.getFrequentRenterPoints()).append("</points>\n");
            xml.append("    </rental>\n");
        }
        
        xml.append("  </rentals>\n");
        xml.append("  <totalAmount>").append(customer.getTotalAmount()).append("</totalAmount>\n");
        xml.append("  <frequentRenterPoints>").append(customer.getFrequentRenterPoints()).append("</frequentRenterPoints>\n");
        xml.append("</statement>");
        
        return xml.toString();
    }
    
    public void printXmlStatement() {
        System.out.println(xmlStatement());
    }
}