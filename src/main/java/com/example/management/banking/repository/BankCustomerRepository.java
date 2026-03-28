package com.example.management.banking.repository;

import com.example.management.banking.entity.BankCustomer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BankCustomerRepository extends JpaRepository<BankCustomer, Long> {
}
