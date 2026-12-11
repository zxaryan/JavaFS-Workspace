package com.bank.customer_service.entity;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
public class Customer {

    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String phoneNumber;
    private String address;
}
