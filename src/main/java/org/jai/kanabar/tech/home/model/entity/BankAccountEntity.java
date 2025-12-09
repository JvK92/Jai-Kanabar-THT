package org.jai.kanabar.tech.home.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.jai.kanabar.tech.home.model.enums.AccountType;
import org.jai.kanabar.tech.home.model.enums.Currency;
import org.jai.kanabar.tech.home.model.enums.SortCode;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "accounts")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BankAccountEntity {

    @Id
    @Column(nullable = false, unique = true)
    private String accountNumber; // Acts as the PK

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private SortCode sortCode; // Assuming SortCode is an Enum based on your DTOs

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private AccountType accountType;

    @Column(nullable = false)
    private BigDecimal balance;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Currency currency;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private OffsetDateTime createdTimestamp;

    @UpdateTimestamp
    private OffsetDateTime updatedTimestamp;
}