package BankingManagementSystem;

public class Customer {

    private int customerId;
    private String customerName;
    private long mobileNumber;
    private String email;
    private String address;

    public Customer(int customerId, String cusotmerName, long mobileNumber, String email, String address) {
        this.customerId = customerId;
        this.customerName = cusotmerName;
        this.mobileNumber = mobileNumber;
        this.email = email;
        this.address = address;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public long getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(long mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void displayCustomerDetails() {
        System.out.println("==============================");
        System.out.println("Customer id :" + customerId +
                " \nCustomer Name :" + customerName +
                "\nMobile number :" + mobileNumber +
                "\nEmail id :" + email +
                "\nAddress :" + address
        );

        System.out.println("===============================");
    }


}
