package org.example.dressstore.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/payments")
public class PaymentController {

    @PostMapping
    ResponseEntity<?> processPayment(){return ResponseEntity.ok().build();}

    @GetMapping("/{orderId}")
    public ResponseEntity<?> getPayments(@RequestParam Integer orderId){return ResponseEntity.ok().build();}
}
