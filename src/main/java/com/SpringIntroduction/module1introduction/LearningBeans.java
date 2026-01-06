package com.SpringIntroduction.module1introduction;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class LearningBeans {

    public void BeansIntroduction(){
        System.out.println("Beans finished!!!");
    }

    @PostConstruct
    public void learnBeans(){
        System.out.println("Before bean");
    }

    @PreDestroy
    public void destroyBean(){
        System.out.println("After destroy");
    }
}
