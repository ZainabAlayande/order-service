package com.example.orderservice;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

    @GetMapping("/orders")
    public String getProducts() {
        return "List of orders from ORDER-SERVICE";
    }

}
