package org.example.dressstore.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/payments")
public class PaymentController {

    @PreAuthorize("hasRole('USER')")
    @PostMapping
    ResponseEntity<?> processPayment(){return ResponseEntity.ok().build();}

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{orderId}")
    public ResponseEntity<?> getPayments(@RequestParam Integer orderId){return ResponseEntity.ok().build();}
}
