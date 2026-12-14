package com.crunchycode;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ItemService service = new ItemService();
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt(sc, "Choose an option: ");
            switch (choice) {
                case 1 -> addItem(sc, service);
                case 2 -> printItems(service.getAll());
                case 3 -> searchItems(sc, service);
                case 4 -> deleteItem(sc, service);
                case 5 -> showSummary(service);
                case 0 -> running = false;
                default -> System.out.println("Invalid option.");
            }
        }
        System.out.println("Goodbye!");
    }

    static void printMenu() {
        System.out.println("\n1. Add  2. List  3. Search  4. Delete  5. Summary  0. Exit");
    }

    static void addItem(Scanner sc, ItemService service) {
        String name = readText(sc, "Name: ");
        double value = readDouble(sc, "Value: ");
        service.add(new Item(name, value));
        System.out.println("Added.");
    }

    static void printItems(List<Item> list) {
        if (list.isEmpty()) {
            System.out.println("No records yet.");
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            System.out.println((i + 1) + ". " + list.get(i));
        }
    }

    static void searchItems(Scanner sc, ItemService service) {
        String query = readText(sc, "Search for: ");
        List<Item> matches = service.search(query);
        if (matches.isEmpty()) {
            System.out.println("No match found.");
        } else {
            for (Item item : matches) {
                System.out.println(item);
            }
        }
    }

    static void deleteItem(Scanner sc, ItemService service) {
        printItems(service.getAll());
        if (service.count() == 0) {
            return;
        }
        int number = readInt(sc, "Record number to delete: ");
        if (service.delete(number - 1)) {
            System.out.println("Deleted.");
        } else {
            System.out.println("Invalid record number.");
        }
    }

    static void showSummary(ItemService service) {
        if (service.count() == 0) {
            System.out.println("No records yet.");
            return;
        }
        System.out.println("--- Summary ---");
        System.out.println("Records: " + service.count());
        System.out.println("Total:   " + service.total());
        System.out.printf("Average: %.2f%n", service.average());
        System.out.println("Highest: " + service.highest());
        System.out.println("Lowest:  " + service.lowest());
    }

    static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }

    static String readText(Scanner sc, String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    static double readDouble(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
