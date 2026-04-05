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
public class Chaf extends Employee implements printTaple  {

    public Chaf( String name,int id, double salary) {
        super(id, name, salary);
    }
    
    @Override
  public void printDetails(){}
}
