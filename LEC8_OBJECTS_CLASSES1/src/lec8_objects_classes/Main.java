/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lec8_objects_classes;

/**
 *
 * @author DELL
 */
public static void main(String[] args) {

        Student s = new Student("Tony", 20);
        s.showInfo();

        Calculator c = new Calculator();
        System.out.println("Sum: " + c.add(3, 5));

        Person p = new Person();
        p.setName("John");
        System.out.println("Name: " + p.getName());

        new Counter();
        new Counter();
        System.out.println("Count: " + Counter.count);
    }
}
