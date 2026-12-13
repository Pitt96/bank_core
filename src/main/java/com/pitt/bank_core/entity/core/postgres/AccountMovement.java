package com.pitt.bank_core.entity.core.postgres;

import com.pitt.bank_core.entity.base.GenericEntity;
import com.pitt.bank_core.entity.enums.MovementType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * Entity that represents a financial movement
 * performed on a bank account, such as a deposit,
 * withdrawal, or transfer.
 */
@Getter
@Setter
@Entity
@Table(name = "account_movements")
public class AccountMovement extends GenericEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "account_id", nullable = false)
    private BankAccount account;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private MovementType type;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal amount;

    @Column(length = 250)
    private String description;

    @Column(name = "reference_code", unique = true, length = 50)
    private String referenceCode;
}
