package com.example.demo.engine;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class PetrolEngine implements Engine{
        public void DieselEngine(){
            System.out.println("Petrol engine bean created");
        }

    @Override
    public void start() {
        System.out.println("petrol engine start");
    }
}
