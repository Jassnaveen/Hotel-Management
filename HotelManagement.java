public import java.io.*;
import java.util.*;

class FoodItem {
    String name;
    int quantity;

    FoodItem(String name, int quantity) {
        this.name = name;
        this.quantity = quantity;
    }
}

public class HotelManagement {
    static Map<String, FoodItem> menu = new HashMap<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // Initial Stock
        menu.put("Dosa", new FoodItem("Dosa", 20));
        menu.put("Idly", new FoodItem("Idly", 30));
        menu.put("Vada", new FoodItem("Vada", 25));
        menu.put("Poori", new FoodItem("Poori", 15));
        menu.put("Pongal", new FoodItem("Pongal", 10));

        while (true) {
            System.out.println("\n--- Hotel Management System ---");
            System.out.println("1. Show Menu");
            System.out.println("2. Take Order");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    showMenu();
                    break;
                case 2:
                    takeOrder();
                    break;
                case 3:
                    System.out.println("Thank you! Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void showMenu() {
        System.out.println("\n--- Available Food ---");
        for (FoodItem item : menu.values()) {
            System.out.println(item.name + " - " + item.quantity + " left");
        }
    }

    static void takeOrder() {
        sc.nextLine(); // clear buffer
        System.out.print("Enter customer name: ");
        String customer = sc.nextLine();

        System.out.print("Enter food name: ");
        String food = sc.nextLine();

        if (!menu.containsKey(food)) {
            System.out.println("❌ Item not available!");
            return;
        }

        FoodItem item = menu.get(food);
        System.out.print("Enter quantity: ");
        int qty = sc.nextInt();

        if (qty > item.quantity) {
            System.out.println("❌ Not enough stock! Only " + item.quantity + " left.");
        } else {
            item.quantity -= qty;
            System.out.println("✅ Order placed successfully!");

            // Save to file
            saveOrderToFile(customer, food, qty);
        }
    }

    static void saveOrderToFile(String customer, String food, int qty) {
        try (FileWriter fw = new FileWriter("orders.txt", true)) {
            fw.write("Customer: " + customer + 
                     ", Food: " + food + 
                     ", Quantity: " + qty + "\n");
        } catch (IOException e) {
            System.out.println("Error saving order: " + e.getMessage());
        }
    }
} {
    
}
