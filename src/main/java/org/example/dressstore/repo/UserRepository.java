package org.example.dressstore.repo;

import org.example.dressstore.domains.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface UserRepository extends JpaRepository<Users,Integer> {
    Users findByEmail(String email);
}
