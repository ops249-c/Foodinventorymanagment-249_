package service;

import java.util.ArrayList;
import java.util.List;
import model.FoodOrder;

public class OrderService {
    private List<FoodOrder> orders = new ArrayList<>();

    public OrderService() {
        // Default sample data including Lamiya Akter
        orders.add(new FoodOrder("ORD-101", "Lamiya Akter", "Chicken Burger", 2, 220.0, "Ready"));
        orders.add(new FoodOrder("ORD-102", "Faria Hossain", "Chicken Momo", 1, 180.0, "Preparing"));
        orders.add(new FoodOrder("ORD-103", "Samiul Islam", "Beef Shawarma", 2, 250.0, "Preparing"));
        orders.add(new FoodOrder("ORD-104", "Nusrat Jahan", "Fried Rice", 1, 200.0, "Ready"));
    }

    public List<FoodOrder> getAllOrders() {
        return orders;
    }

    public boolean addOrder(FoodOrder order) {
        if (findById(order.getOrderId()) != null) return false;
        orders.add(order);
        return true;
    }

    public FoodOrder findById(String id) {
        for (FoodOrder o : orders) {
            if (o.getOrderId().equalsIgnoreCase(id.trim())) return o;
        }
        return null;
    }

    public boolean updateOrder(String id, String customer, String food, int qty, double price) {
        FoodOrder o = findById(id);
        if (o == null) return false;
        o.setCustomerName(customer);
        o.setFoodItem(food);
        o.setQuantity(qty);
        o.setUnitPrice(price);
        return true;
    }

    public boolean deleteOrder(String id) {
        FoodOrder o = findById(id);
        return o != null && orders.remove(o);
    }

    public boolean updateStatus(String id, String newStatus) {
        FoodOrder o = findById(id);
        if (o == null) return false;
        o.setStatus(newStatus);
        return true;
    }

    public int countByStatus(String status) {
        int count = 0;
        for (FoodOrder o : orders) {
            if (o.getStatus().equalsIgnoreCase(status)) count++;
        }
        return count;
    }
}