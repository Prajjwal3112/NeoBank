package com.neobank.neobank_backend.model.entity;


import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "transactions")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;
    private String reference;
    @ManyToOne
    private Account fromAccount;
    @ManyToOne
    private Account toAccount;
    private BigDecimal amount;
    private Instant createdAt = Instant.now();
    private String status;
    private String type;
}
