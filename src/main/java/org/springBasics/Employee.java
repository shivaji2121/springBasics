package org.springBasics;

import org.springframework.stereotype.Component;

@Component
public class Employee {
    private String name;

    public String greet(){
        return "hello hii "+name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
