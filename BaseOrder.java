package model;

// Student Name: Lamiya Akter | Student ID: 252-35-249
public abstract class BaseOrder {
    private String orderId;
    private String customerName;

    public BaseOrder(String orderId, String customerName) {
        this.orderId = orderId;
        this.customerName = customerName;
    }

    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public abstract double calculateTotal();
}