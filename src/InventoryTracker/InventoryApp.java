package InventoryTracker;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class InventoryApp {
    static Scanner scanner = new Scanner(System.in);
    private static final ArrayList<Item> inventory = new ArrayList<>();

    public static void main(String[] args) {

        while (true) {
            try {
                printMenu();
                int choice = scanner.nextInt(); // grabbing user choice
                scanner.nextLine(); // calling method to inventory menu

                if (choice > 5) {
                    System.out.println("Enter a choice 1-5.");
                }

                switch (choice) {
                    case 1:
                        addItem();
                        break;
                    case 2:
                        viewItems();
                        break;
                    case 3:
                        updateItemQuantity();
                        break;
                    case 4:
                        deleteItem();
                        break;
                    case 5:
                        System.out.println("Shutting down...");
                        return;
                }


            } catch (InputMismatchException e) {
                System.out.println("Must enter a choice 1-5.");
                scanner.next();
            }
        }
    }

    public static void printMenu() {
        System.out.println("\n---- Inventory Tracker ----");
        System.out.println("1. Add item");
        System.out.println("2. View item");
        System.out.println("3. Update item quantity");
        System.out.println("4. Delete item");
        System.out.println("5. Exit");
        System.out.print("Select a choice: ");
    }

    public static void addItem() {
        System.out.print("What item would you like to add? ");
        String name = scanner.next();
        boolean valid = false;

        while (!valid) {
            try {
                System.out.print("\nQuantity to add: ");
                int quantity = scanner.nextInt();
                if (quantity < 1) {
                    System.out.println("Quantity must be above 0.");
                } else {
                    scanner.nextLine();
                    valid = true;

                    Item item = new Item(name, quantity);
                    inventory.add(item);

                    System.out.println("Item added.");
                }


            } catch (InputMismatchException e) {
                System.out.println("Must input an integer.");
                scanner.next();
            }
        }
    }

    public static void viewItems() {
        if (inventory.isEmpty()) {
            System.out.println("No items in inventory.");
            return;
        }
        System.out.println("\n** Inventory **");
        for (int i = 0; i < inventory.size(); i++) {
            System.out.println((i + 1) + ") " + inventory.get(i));
        }
    }

    public static void updateItemQuantity() {
        while (true) {
            try {
                viewItems();
                if (inventory.isEmpty()) {
                    return;
                }
                System.out.print("\nPlease enter the item number: ");
                int index = scanner.nextInt();
                scanner.nextLine();
                if (index < 1 || index > inventory.size()) {
                    System.out.println("Item number does not exist.");
                } else {
                    System.out.print("Enter new quantity: ");
                    int quantity = scanner.nextInt();
                    Item itemToUpdate = inventory.get(index - 1);
                    itemToUpdate.setQuantity(quantity);
                    System.out.println("Quantity updated.");
                    break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Must enter an item choice.");
                scanner.next();
            }
        }
    }

    public static void deleteItem() {
        viewItems();
        if (inventory.isEmpty()) {
            return;
        }
        System.out.println("Which item number would you like to delete? ");
        int item = scanner.nextInt();
        Item deleteNumber = inventory.get(item - 1);
        inventory.remove(deleteNumber);
        System.out.println("Item deleted.");
    }
}



