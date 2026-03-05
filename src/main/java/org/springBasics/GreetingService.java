package org.springBasics;

public class GreetingService {

    public GreetingService() {
        System.out.println("GreetingService Bean Created");
    }

    public void greet() {
        System.out.println("Hello! Spring Bean is working.");
    }
}