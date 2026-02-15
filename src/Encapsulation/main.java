/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Encapsulation;

/**
 *
 * @author User
 */
public class main {
    public static void main(String[]args){
    
    person p1=new person("Nisal", 25);
    
    System.out.println("Name : " +p1.getName());
    System.out.println("Age : " +p1.getAge());
    
    p1.setAge(26);
        System.out.println("Updated age is : "+p1.getAge());
    }
}
