package com.sensor.simulator;

/**
 * A dynamic data container that automatically doubles its internal storage capacity
 * via manual array reference shifting and data copying loops when full.
 * 
 * @author Axel Castañeda
 */
public class DynamicContainer {

    private int arrayElements[];
    private int cont;

    public DynamicContainer() {
        this.arrayElements = new int[2];
        this.cont = 0;
    }

    public void addElement(int element) {
        if (cont == arrayElements.length) {
            int newArray[] = new int[arrayElements.length * 2];
            for (int i = 0; i < cont; i++) {
                newArray[i] = arrayElements[i];
            }
            this.arrayElements = newArray;
        }
        arrayElements[cont] = element;
        cont++;

    }

    public void printStatus() {
        System.out.println("Capacity: " + arrayElements.length);
        System.out.println("Elements: " + cont);
    }
}
