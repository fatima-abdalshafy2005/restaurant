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
public class Waiter extends Employee implements printTaple {
    public Waiter(String name,int id, double salary) {
        super(id, name, salary);
    }
      public void printDetails(){
      System.out.println("Waiter  Name : "+name+" Id : "+id);
  }  
}
