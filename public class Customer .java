public class Customer {

    private String customerId;
    private String companyName;
    private String contactPerson;


    public Customer(String customerId, String companyName, String contactPerson) {
        this.customerId = customerId;
        this.companyName = companyName;
        this.contactPerson = contactPerson;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getContactPerson() {
        return contactPerson;
    }


    @Override
    public String toString() {
        return "Customer{" +
                "customerId='" + customerId + '\'' +
                ", companyName='" + companyName + '\'' +
                ", contactPerson='" + contactPerson + '\'' +
                '}';
        
    }
}
