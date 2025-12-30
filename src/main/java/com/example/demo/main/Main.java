package com.example.demo.main;

import com.example.demo.config.AppConfig;
import com.example.demo.engine.DieselEngine;
import com.example.demo.service.CarService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        CarService carService= context.getBean(CarService.class);
        carService.drive();
        System.out.println("------");

        DieselEngine diselEngine =context.getBean(DieselEngine.class);
        diselEngine.start();

    }
}