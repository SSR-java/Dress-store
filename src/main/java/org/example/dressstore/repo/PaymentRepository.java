package org.example.dressstore.repo;

import org.example.dressstore.domains.Payments;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentRepository extends JpaRepository<Payments,Integer> {
}
