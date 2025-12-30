package com.example.demo.engine;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class DieselEngine implements Engine {
    public void PetrolEngine(){
        System.out.println("Desel Engine bean created");
    }

    @Override
    public void start() {
        System.out.println("Desel engine start");
    }
}
