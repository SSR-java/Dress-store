package org.example.dressstore.services;

import org.example.dressstore.domains.Payments;

public interface PaymentService {
    void createPayment(Payments payments);
    Payments getPaymentsInfo(Payments payments);
}
