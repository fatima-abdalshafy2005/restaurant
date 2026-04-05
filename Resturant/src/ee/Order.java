/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ee;

/**
 *
 * @author fatima
 */  import java.util.ArrayList;
public class Order implements printTaple {




     ArrayList<Menu> items = new ArrayList<>();

    public void addItem(Menu item) {
        items.add(item);
    }

    
    public double PayMent() {
        double total = 0;
        for (Menu item : items) {
            total += item.getPrice();
        }
        return total;
    }

    @Override
    public void printDetails() {
        System.out.println("===== Order =====");
        for (Menu item : items) {
            System.out.println(item.getName() + " - " + item.getPrice());
        }
        System.out.println("Total: " + PayMent());
    }
}
  

