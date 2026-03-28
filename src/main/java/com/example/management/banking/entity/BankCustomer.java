package com.example.management.banking.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "bank_customer")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BankCustomer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;

    @OneToMany(mappedBy = "customer")
    private List<Account> accounts = new ArrayList<>();
}
