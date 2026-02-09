package com.alice.bakery;

import org.springframework.stereotype.Component;

@Component
public class ChocalateSyrup implements Syrup{
    @Override
    public String getSyrupType(){
        return "Chocalate Syrup";
    }
}
