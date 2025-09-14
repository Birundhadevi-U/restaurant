package restaurantmanage;

import java.util.ArrayList;
import java.util.List;

public class Menu {
    private List<MenuItem> items;

    public Menu() {
        items = new ArrayList<>();
        items.add(new MenuItem(1, "Pizza", 150, "Food"));
        items.add(new MenuItem(2, "Burger", 100, "Food"));
        items.add(new MenuItem(3, "Coke", 40, "Beverage"));
        items.add(new MenuItem(4, "Juice", 60, "Beverage"));
    }

    public void displayMenuByCategory(String category) {
        System.out.println("\n--- " + category + " Menu ---");
        for (MenuItem item : items) {
            if (item.getCategory().equalsIgnoreCase(category)) {
                System.out.println(item);
            }
        }
    }

    public MenuItem getItemById(int id) {
        for (MenuItem item : items) {
            if (item.getId() == id) {
                return item;
            }
        }
        return null;
    }
}
