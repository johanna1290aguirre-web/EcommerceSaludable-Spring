package com.ecommercesaludable.ecommerce_spring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EcommerceApplication {

    public static void main(String[] args) {
        SpringApplication.run(EcommerceApplication.class, args);
        System.out.println("======================================");
        System.out.println("✅ ECOMMERCE SALUDABLE INICIADO CORRECTAMENTE");
        System.out.println("🌐 http://localhost:8080");
        System.out.println("======================================");
    }
}
