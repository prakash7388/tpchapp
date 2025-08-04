package com.Zettabolt.tpchapp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Zettabolt.tpchapp.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {}

