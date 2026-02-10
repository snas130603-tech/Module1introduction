package com.SpringIntroduction.module1introduction.practiceAssignDI;

import org.springframework.stereotype.Component;

@Component
public class Campaign {

    String name;
    String beneficiaryName;
    int age;
    String disease;

    public Campaign() {
        this.name = "Sahil";
        this.beneficiaryName = "Alex";
        this.age = 22;
        this.disease = "Brain Tumor";
    }

    public void getDetails(){
        System.out.println("Campaign Details ");
        System.out.println("Name " + name + " beneficiaryName " + beneficiaryName + " age " + age + " disease " + disease);
    }

}
