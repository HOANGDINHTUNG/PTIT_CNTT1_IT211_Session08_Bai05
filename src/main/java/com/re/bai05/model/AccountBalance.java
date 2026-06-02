package com.re.bai05.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "account_balances")
public class AccountBalance {

    @Id
    @Column(nullable = false, length = 50)
    private String username;

    @Column(nullable = false)
    private Double cashAvailable;

}
