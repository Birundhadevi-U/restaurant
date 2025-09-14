package restaurantmanage;
import java.util.HashMap;
import java.util.Map;
public class Order{
    private Map<MenuItem, Integer> orderItems;
    public Order(){
        orderItems = new HashMap<>();
    }
    public void addItem(MenuItem item, int quantity) {
        orderItems.put(item, orderItems.getOrDefault(item, 0) + quantity);
    }
    public double calculateTotal(){
        double total = 0;
        for (Map.Entry<MenuItem, Integer> entry : orderItems.entrySet()) {
            total += entry.getKey().getPrice() * entry.getValue();
        }
        return total;
    }
    public void displayOrder(){
        System.out.println("\n--- Your Order ---");
        for (Map.Entry<MenuItem, Integer> entry : orderItems.entrySet()) {
            System.out.println(entry.getKey().getName() + " x" + entry.getValue() + 
                               " = ₹" + (entry.getKey().getPrice() * entry.getValue()));
        }
        System.out.println("Total = ₹" + calculateTotal());
    }
}

