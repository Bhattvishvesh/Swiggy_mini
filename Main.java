package com.SwiggyOOP;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Your Name:");
        String name = sc.nextLine();

        System.out.println("Enter Your PhoneNo:");
        String phoneNo = sc.nextLine();

        System.out.println("Enter Your E-mail:");
        String email = sc.nextLine();

        System.out.println("Enter Your Address:");
        String address = sc.nextLine();

        User u = new Customer(name, phoneNo, email, address);
        System.out.println(u.userDetails());

        FoodItem menu1[] = {
                new FoodItem("Pizza", 180.0),
                new FoodItem("Burger", 120.0),
                new FoodItem("Sandwich", 80.0),
                new FoodItem("Pasta", 140.0)
        };

        FoodItem menu2[] = {
                new FoodItem("pizza", 200.0),
                new FoodItem("Burger", 250.0),
                new FoodItem("Sandwich", 60.0),
                new FoodItem("Veg Pulao", 130.0)
        };

        Restaurant restaurant[] = {
                new Restaurant("Spice Villa", menu1),
                new Restaurant("Mehfil", menu2)
        };

        String rName[] = {"Spice Villa", "Mehfil"};
        showRestaurant(rName);

        Restaurant res = null;

        while (true) {
            System.out.print("Choice: ");
            int rChoice = Integer.parseInt(sc.nextLine());

            if (rChoice >= 1 && rChoice <= rName.length) {
                res = restaurant[rChoice - 1];
                break;
            } else {
                System.out.println("Invalid Restaurant Choice, try again!");
            }
        }

        res.displayMenu();

        System.out.print("Select Item Number: ");
        int itemNo = Integer.parseInt(sc.nextLine());

        FoodItem selectedItem = res.getItem(itemNo);
        if (selectedItem == null) {
            System.out.println("Invalid item selected");
            sc.close();
            return;
        }

        System.out.print("Enter Quantity: ");
        int quantity = Integer.parseInt(sc.nextLine());

        OrderManagament order =
                new OrderManagament(new FoodItem[]{selectedItem}, new int[]{quantity});

        order.displayOrder();

        System.out.println("Select Payment Method:");
        System.out.println("1. PhonePe");
        System.out.println("2. Credit Card");

        int pay = Integer.parseInt(sc.nextLine());

        PaymentValidation payment =
                (pay == 1) ? new PhonePe() : new CreditCard();

        payment.amount(order.calculateBill());

        sc.close();
    }

    private static void showRestaurant(String[] rName) {
        System.out.println("Select Restaurant:");
        for (int i = 0; i < rName.length; i++) {
            System.out.println((i + 1) + ". " + rName[i]);
        }
    }
}
