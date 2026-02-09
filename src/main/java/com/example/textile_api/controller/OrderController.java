package com.example.textile_api.controller;

import com.example.textile_api.model.Order;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class OrderController {

    private List<Order> orders = new ArrayList<>();

    // POST: add order
    @PostMapping("/orders")
    public String addOrder(@RequestBody Order order) {
        orders.add(order);
        return "Order added successfully";
    }

    // GET: view orders
    @GetMapping("/orders")
    public List<Order> getOrders() {
        return orders;
    }
}

