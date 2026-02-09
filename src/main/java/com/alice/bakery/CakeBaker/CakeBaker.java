package com.alice.bakery.CakeBaker;

import com.alice.bakery.Frosting;
import com.alice.bakery.Syrup;

public class CakeBaker {
    private final Frosting frosting;
    private final Syrup syrup;

    public CakeBaker(Frosting frosting, Syrup syrup){
        this.frosting = frosting;
        this.syrup = syrup;
    }

    public void cakeBake(){
        System.out.println("Cake Bake");
        System.out.println("-" + frosting.getFrostingType());
        System.out.println("-" + syrup.getSyrupType());
    }
}
