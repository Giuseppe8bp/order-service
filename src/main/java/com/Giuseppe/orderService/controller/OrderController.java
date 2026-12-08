package com.Giuseppe.orderService.controller;

import com.Giuseppe.orderService.Order;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.ArrayList;
import java.util.List;

@RestController
public class OrderController {

    private final List<Order> orders = new ArrayList<>();
    private long nextId = 1;

    @GetMapping("/orders")
    public List<Order> getOrders() {
        return orders;
    }

    @PostMapping("/add")
    public String addOrder(@RequestBody String name) {
        Order order = new Order(nextId++, name);
        orders.add(order);
        return "Ordine aggiunto";
    }

    @PutMapping("/orders/{id}")
    public ResponseEntity<String> updateOrder(
            @PathVariable("id") Long id,
            @RequestBody String name) {

        for (Order order : orders) {
            if (order.getId().equals(id)) {
                order.setName(name);
                return ResponseEntity.ok("Ordine modificato");
            }
        }

        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/orders/{id}")
    public ResponseEntity<String> deleteOrder(
            @PathVariable("id") Long id) {

        boolean removed = orders.removeIf(
                order -> order.getId().equals(id));

        if (removed) {
            return ResponseEntity.ok("Ordine eliminato");
        }

        return ResponseEntity.notFound().build();
    }
}