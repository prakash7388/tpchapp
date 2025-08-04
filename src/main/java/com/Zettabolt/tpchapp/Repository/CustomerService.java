package com.Zettabolt.tpchapp.Repository;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.Zettabolt.tpchapp.entity.Customer;

import jakarta.persistence.EntityNotFoundException;

@Service
public class CustomerService {
    private final CustomerRepository repo;

    public CustomerService(CustomerRepository repo) {
        this.repo = repo;
    }

    public Customer create(Customer c) { return repo.save(c); }
    public Optional<Customer> read(Integer id) { return repo.findById(id); }
    public Customer update(Integer id, Customer updated) {
        return repo.findById(id).map(c -> {
            c.setNation(updated.getNation());
            return repo.save(c);
        }).orElseThrow(() -> new EntityNotFoundException("Customer not found"));
    }
    public void delete(Integer id) { repo.deleteById(id); }
}

