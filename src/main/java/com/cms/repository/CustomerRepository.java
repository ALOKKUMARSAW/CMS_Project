package com.cms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.cms.entity.Customer;

import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    Optional<Customer> findByUsername(String username);

    boolean existsByUsername(String username); 
}