package view;

import model.Chocolate;

import java.util.Scanner;

public class ChocolateView {

    Scanner sc = new Scanner(System.in);

    // Menu
    public int showMenu() {

        System.out.println("\n===== CHOCOLATE SHOP MANAGEMENT =====");
        System.out.println("1. Add Chocolate");
        System.out.println("2. View Chocolates");
        System.out.println("3. Update Quantity");
        System.out.println("4. Delete Chocolate");
        System.out.println("5. Exit");

        System.out.print("Enter Choice: ");

        return sc.nextInt();
    }

    // Get Chocolate Details
    public Chocolate getChocolateDetails() {

        System.out.print("Enter Chocolate ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Chocolate Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();

        return new Chocolate(id, name, price, quantity);
    }

    // Get ID
    public int getChocolateId() {

        System.out.print("Enter Chocolate ID: ");
        return sc.nextInt();
    }

    // Get Quantity
    public int getNewQuantity() {

        System.out.print("Enter New Quantity: ");
        return sc.nextInt();
    }

    // Display Chocolate
    public void displayChocolate(Chocolate c) {

        System.out.println("--------------------------------");
        System.out.println("ID       : " + c.getId());
        System.out.println("Name     : " + c.getName());
        System.out.println("Price    : " + c.getPrice());
        System.out.println("Quantity : " + c.getQuantity());
    }

    // Message
    public void showMessage(String msg) {

        System.out.println(msg);
    }
}