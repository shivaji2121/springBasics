package org.springBasics;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("singleton")
public class Mobile {

    public Mobile(){
        System.out.println("1.bean is initialised");
    }

    @PostConstruct
    public void mobileCreated(){
        System.out.println("2.mobile is created...");
    }

    @PreDestroy
    public void mobileBeanDestroyed(){
        System.out.println("finally mobile bean is destroyed");
    }
}
