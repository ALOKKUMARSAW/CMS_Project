package com.cms.service;

import org.springframework.stereotype.Service;
import com.cms.entity.Customer;
import com.cms.repository.CustomerRepository;

import java.util.Optional;

@Service
public class CustomerServiceImplementation implements CustomerService {

    private CustomerRepository cusRepo;

    public CustomerServiceImplementation(CustomerRepository cusRepo) {
        this.cusRepo = cusRepo;
    }

    @Override
    public boolean validate(Customer cus) {

        Optional<Customer> dbCustomer = cusRepo.findByUsername(cus.getUsername());

        if (dbCustomer.isPresent()) {
            return cus.getPassword().equals(dbCustomer.get().getPassword());
        }

        return false;
    }

    @Override
    public String addUser(Customer cus) {

        if (cusRepo.existsByUsername(cus.getUsername())) {
            return "User already exists!";
        }

        cusRepo.save(cus);
        return "User registered successfully!";
    }
}