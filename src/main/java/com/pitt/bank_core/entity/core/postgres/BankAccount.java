package com.pitt.bank_core.entity.core.postgres;

import com.pitt.bank_core.entity.base.ClientEntity;
import com.pitt.bank_core.entity.base.GenericEntity;
import com.pitt.bank_core.entity.enums.AccountStatus;
import com.pitt.bank_core.entity.enums.AccountType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * Entity that represents a bank account.
 * Stores account information, current balance, status,
 * and its relationship with the account owner.
 */
@Getter
@Setter
@Entity
@Table(name = "bank_accounts")
public class BankAccount extends GenericEntity {

    @Column(name = "account_number",
            nullable = false, unique = true, length = 20)
    private String accountNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "account_type", nullable = false, length = 20)
    private AccountType accountType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private AccountStatus status;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal balance;

    @Version
    private Long version;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "client_id", nullable = false)
    private ClientEntity client;
}