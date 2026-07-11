package com.sensor.simulator;

/**
 * A fixed-capacity data container that restricts elements to a strict limit
 * and throws a buffer overflow error when capacity is exceeded.
 * 
 * @author Axel Castañeda
 */
public class StaticContainer {

    int arrayElements[] = new int[4];
    int cont = 0;

    public void addElement(int element) {
        if (cont < arrayElements.length) {
            arrayElements[cont] = element;
            cont++;
        } else {
            System.out.println("Error: Buffer overflow. Static container capacity reached.");
            return;
        }

    }

    public void printStatus() {
        System.out.println("Capacity: " + arrayElements.length);
        System.out.println("Elements: " + cont);
    }
}
