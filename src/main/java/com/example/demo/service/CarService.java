package com.example.demo.service;

import com.example.demo.engine.Engine;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class CarService {
    private final Engine engine;
    private  String ownerName;
    @Autowired
    public CarService(Engine engine) {
        this.engine = engine;
    }

    @Bean
    public String ownerName() {
        return "Aman";
    }

    @Autowired
    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
        System.out.println("Setter injection done");
    }

//    public String ownerName() {
//        return "Aman";
//    }



    public void drive() {
        System.out.println("Owner: " + ownerName);
        engine.start();
        System.out.println("Car is running");
    }



}
