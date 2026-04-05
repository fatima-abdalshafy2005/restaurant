/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ee;

/**
 *
 * @author fatima
 */
public class Menu {
     private String name;
  private double price;
 private int count = 0;

    public int getCount() {
        return count;
    }
    public Menu(String name, double price) {
        this.name = name;
        this.price = price;
    }

    

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
    public void increaseCount() {
        count++;}
}
