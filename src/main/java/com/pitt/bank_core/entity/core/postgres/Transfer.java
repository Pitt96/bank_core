package com.pitt.bank_core.entity.core.postgres;

import com.pitt.bank_core.entity.base.GenericEntity;
import com.pitt.bank_core.entity.enums.TransferStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * Entity that represents a money transfer between
 * two bank accounts, including its amount, status,
 * and transaction reference.
 */
@Getter
@Setter
@Entity
@Table(name = "transfers")
public class Transfer extends GenericEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "origin_account_id", nullable = false)
    private BankAccount originAccount;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "destination_account_id", nullable = false)
    private BankAccount destinationAccount;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TransferStatus status;

    @Column(name = "reference_code",
            nullable = false, unique = true, length = 50)
    private String referenceCode;

    @Column(length = 250)
    private String description;
}