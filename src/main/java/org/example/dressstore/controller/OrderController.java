package org.example.dressstore.controller;

import org.springframework.core.annotation.Order;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

    @PostMapping
    public ResponseEntity<?> createOrder(@RequestBody Order order){
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{userId}")
    public ResponseEntity<?> getOrders(@RequestParam Integer id){
        return ResponseEntity.ok().build();
    }

    @GetMapping("/details/{orderId}")
    public ResponseEntity<?> getOrderDetails(@RequestParam Integer orderId){
        return ResponseEntity.ok().build();
    }

    @PutMapping("/cancel/{orderId}")
    public ResponseEntity<?> cancelOrder(@RequestParam Integer orderId){
        return ResponseEntity.ok().build();
    }

}
