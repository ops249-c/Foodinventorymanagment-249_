package model;

public class FoodOrder extends BaseOrder {
    private String foodItem;
    private int quantity;
    private double unitPrice;
    private String status; // Preparing, Ready, Delivered

    public FoodOrder(String orderId, String customerName, String foodItem, int quantity, double unitPrice, String status) {
        super(orderId, customerName);
        this.foodItem = foodItem;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.status = status;
    }

    public String getFoodItem() { return foodItem; }
    public void setFoodItem(String foodItem) { this.foodItem = foodItem; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(double unitPrice) { this.unitPrice = unitPrice; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public double calculateTotal() {
        return quantity * unitPrice;
    }
}