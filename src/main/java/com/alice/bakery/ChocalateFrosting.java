package com.alice.bakery;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class ChocalateFrosting implements Frosting {
    @Override
    public String getFrostingType(){
        return "Chocalate Frosting";
    }
}
