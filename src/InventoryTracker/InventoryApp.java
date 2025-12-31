package InventoryTracker;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class InventoryApp {
    static Scanner scanner = new Scanner(System.in);
    private static final ArrayList<Item> inventory = new ArrayList<>(); // creating ArrayList from class Item

    public static void main(String[] args) {

        while (true) {

            printMenu(); // printing menu
            String input = scanner.nextLine().trim();

            int choice;

            try {
                choice = Integer.parseInt(input); // grabbing user choice
            } catch (NumberFormatException e) {
                System.out.println("Must enter a number 1-5.");
                continue;
            }

            if (choice < 1 || choice > 5) {
                System.out.println("Enter choice 1-5.");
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

    /*
    Adds item to ArrayList
    Creates ITEM object and utilizes constructor in ITEM to add item
     */

    public static void addItem() {
        System.out.print("\nEnter item to add (or type q to cancel): ");
        String name = scanner.nextLine();

        if (name.equalsIgnoreCase("q")) {
            System.out.println("Cancelled.");
            return;
        }

        int quantity;

        while (true) {
            System.out.print("Quantity to add: ");
            String quantityLine = scanner.nextLine();

            try {
                quantity = Integer.parseInt(quantityLine);
            } catch (NumberFormatException e) {
                System.out.println("Must input an integer.");
                continue;
            }

            if (quantity < 1) {
                System.out.println("Quantity must be above 0.");
                continue;
            }

            Item item = new Item(name, quantity);
            inventory.add(item);

            System.out.println("Item added.");

            return;
        }
    }

    /*
    Views ArrayList items by for looping through the list.
    Utilizes toString() in ITEM.
    */

    public static void viewItems() {
        if (inventory.isEmpty()) {
            System.out.println("No items in inventory.");
            return;
        }

        System.out.println("\n** Inventory **");

        for (int i = 0; i < inventory.size(); i++) {
            System.out.println("(" + (i + 1) + ") " + inventory.get(i));
        }
    }

    /*
    Updates items by utilizing ITEM object to get index position.
    Sets quantity to users choice with setQuantity(choice)
     */

    public static void updateItemQuantity() {
        if (inventory.isEmpty()) {
            System.out.println("No items in inventory.");
            return;
        }

        viewItems();

        int index;
        while (true) {
            System.out.print("\nEnter the item number (or type q to cancel): ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("q")) {
                System.out.println("Cancelled.");
                return;
            }

            try {
                index = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Must enter a valid item number.");
                continue;
            }

            if (index < 1 || index > inventory.size()) {
                System.out.println("Item number does not exist.");
                System.out.println("Must enter a valid item number.");
                continue;
            }

            break; // valid index
        }

        Item itemToUpdate = inventory.get(index - 1);
        int oldQty = itemToUpdate.getQuantity();

        while (true) {
            System.out.print("Enter new quantity (or type q to cancel): ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("q")) {
                System.out.println("Cancelled.");
                return;
            }

            int newQty;
            try {
                newQty = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Must enter a valid number.");
                continue;
            }

            if (newQty < 1) {
                System.out.println("Enter a quantity higher than 0.");
                continue;
            }

            if (newQty == oldQty) {
                System.out.println("New quantity cannot be the same as the old quantity.");
                continue;
            }

            itemToUpdate.setQuantity(newQty);
            System.out.println("Quantity updated.");
            return;
        }
    }

    /*
    Deletes items by utilizing ITEM object to get index position.
    Utilizes built-in ArrayList remove method to remove item.
     */
    public static void deleteItem() {
        boolean isValid = false;
        int number;

        while (!isValid) {

            viewItems();

            if (inventory.isEmpty()) {
                return;
            }

            System.out.print("\nEnter item number to delete (or type q to cancel): ");
            String item = scanner.nextLine();

            if (item.equalsIgnoreCase("q")) {
                System.out.println("Cancelled.");
                return;
            }

            number = Integer.parseInt(item);
            if (number < 1 || number > inventory.size()) {
                System.out.println("Item does not exist.");
                System.out.println("Must enter a correct item number.");
            } else {
                Item deleteNumber = inventory.get(number - 1);
                inventory.remove(deleteNumber);
                System.out.println("Item deleted.");
                isValid = true;
            }
        }
    }
}





