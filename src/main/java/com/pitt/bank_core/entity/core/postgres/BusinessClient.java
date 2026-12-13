package com.pitt.bank_core.entity.core.postgres;

import com.pitt.bank_core.entity.base.ClientEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "business_clients")
@PrimaryKeyJoinColumn(name = "client_id")
@DiscriminatorValue("BUSINESS")
public class BusinessClient extends ClientEntity {

    @Column(nullable = false, unique = true, length = 11)
    private String ruc;

    @Column(name = "business_name", nullable = false, length = 200)
    private String businessName;
}
