package com.srm.hotel;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FoodOrderApplication {
    public static void main(String[] args) {
        SpringApplication.run(FoodOrderApplication.class, args);
        System.out.println("==============================================");
        System.out.println("  SRM Chettinad Hotel - Server Started!");
        System.out.println("  Customer Page : http://localhost:8080/customer.html");
        System.out.println("  Hotel Admin   : http://localhost:8080/hotel-admin.html");
        System.out.println("==============================================");
    }
}
