package com.sensor.simulator;

/**
 * Application entry point that simulates a hardware sensor stream,
 * testing both static and dynamic memory containersZ
 * 
 * @author Axel Castañeda
 */
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        StaticContainer staticBox = new StaticContainer();
        DynamicContainer dynamicBox = new DynamicContainer();
        Scanner sc = new Scanner(System.in);
        
        System.out.println("===== Static Memory =====");
        for (int i = 0; i < 6; i++) {
            System.out.print("Add an Element: ");
            int num = sc.nextInt();
            staticBox.addElement(num);
            staticBox.printStatus();
        }
        
        System.out.println("\n===== Dynamic Memory =====");
         for (int i = 0; i < 6; i++) {
            System.out.print("Add an Element: ");
            int num = sc.nextInt();
            dynamicBox.addElement(num);
            dynamicBox.printStatus();
        }
    }

}
