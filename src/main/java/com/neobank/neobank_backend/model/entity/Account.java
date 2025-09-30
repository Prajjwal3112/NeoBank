package com.neobank.neobank_backend.model.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "accounts")
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;
    @Column(nullable = false, unique = true)
    private String accountNumber;
    @ManyToOne(optional = false)
    private User owner;
    @Column(nullable = false)
    private String currency = "INR";
    @Column(nullable = false)
    private BigDecimal balance = BigDecimal.ZERO;
    @Version
    private Long version;
    private Instant createdAt = Instant.now();
}
