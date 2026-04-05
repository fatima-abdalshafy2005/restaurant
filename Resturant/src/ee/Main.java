/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ee;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author fatima
 */
public class Main {

    public static void main(String[] args) {
        Scanner k = new Scanner(System.in);

        ArrayList<Menu> meun = new ArrayList<>();
        meun.add(new Menu("Chicken Shawarma", 10));
        meun.add(new Menu("Meat Shawarma", 12));

        meun.add(new Menu("Caesar Salad", 8));
        meun.add(new Menu("Greek Salad", 7));

        meun.add(new Menu("Burger", 12));
        meun.add(new Menu("Cheese Burger", 13));
        Chaf chef = new Chaf("Ali", 1, 500);
        Waiter waiter = new Waiter("Omar", 2, 300);

        Order o = new Order();
        int choice;

        while (true) {

            System.out.println("\n1. Show Menu");
            System.out.println("2. Add Item to Order");
            System.out.println("3. Show Order");
            System.out.println("4. Show Employees");
            System.out.println("5. Most Sold Item");
            System.out.println("6. Exit");

            choice = k.nextInt();

            switch (choice) {

                case 1:

                    System.out.println("===== Menu =====");


                    System.out.println("\n--- Shawarma ---");
                    for (int i = 0; i < meun.size(); i++) {
                        if (meun.get(i).getName().toLowerCase().contains("shawarma")) {
                            System.out.println((i + 1) + "- "
                                    + meun.get(i).getName() + "  "
                                    + meun.get(i).getPrice());
                        }
                    }


                    System.out.println("\n--- Salads ---");
                    for (int i = 0; i < meun.size(); i++) {
                        if (meun.get(i).getName().toLowerCase().contains("salad")) {
                            System.out.println((i + 1) + "- "
                                    + meun.get(i).getName() + "  "
                                    + meun.get(i).getPrice());
                        }
                    }


                    System.out.println("\n--- Burger ---");
                    for (int i = 0; i < meun.size(); i++) {
                        if (meun.get(i).getName().toLowerCase().contains("burger")) {
                            System.out.println((i + 1) + "- "
                                    + meun.get(i).getName() + "  "
                                    + meun.get(i).getPrice());
                        }
                    }

                    break;

                case 2:
                    System.out.println("Choose item number:");
                    int itemIndex = k.nextInt();

                    if (itemIndex >= 1 && itemIndex <= meun.size()) {
                        o.addItem(meun.get(itemIndex - 1));
                        meun.get(itemIndex - 1).increaseCount();
                        System.out.println("Item added successfully ");
                    } else {
                        System.out.println("Invalid choice ");
                    }
                    break;

                case 3:
                    o.printDetails();
                    break;

                case 4:
                    System.out.println("===== Employees =====");
                    System.out.println("Chef: " + chef.name);
                    System.out.println("Waiter: " + waiter.name);
                    break;
                case 5:

                    if (meun.isEmpty()) {
                        System.out.println("Menu is empty");
                        break;
                    }

                    Menu best = meun.get(0);

                    for (Menu item : meun) {
                        if (item.getCount() > best.getCount()) {
                            best = item;
                        }
                    }

                    System.out.println(" Most Sold :");
                    System.out.println(best.getName() + "  Sold: " + best.getCount());

                    break;
                case 6:

                    return;

            }
        }
    }

}
