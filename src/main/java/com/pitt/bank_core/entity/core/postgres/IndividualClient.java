package com.pitt.bank_core.entity.core.postgres;

import com.pitt.bank_core.entity.base.ClientEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "individual_clients")
@PrimaryKeyJoinColumn(name = "client_id")
@DiscriminatorValue("INDIVIDUAL")
public class IndividualClient extends ClientEntity {
    @Column(nullable = false, unique = true, length = 8)
    private String dni;

    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 100)
    private String lastName;
}
