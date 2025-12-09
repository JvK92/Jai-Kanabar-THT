package org.jai.kanabar.tech.home.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.jai.kanabar.tech.home.model.enums.Currency;
import org.jai.kanabar.tech.home.model.enums.TransactionType;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "transactions")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransactionEntity {

    @Id
    @Column(nullable = false, unique = true)
    private String id; // Generated "tan-xxx"

    @Column(nullable = false)
    private BigDecimal amount;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Currency currency;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private TransactionType type;

    private String reference;

    // Relationship: Many Transactions belong to One Account
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "account_number", nullable = false)
    private BankAccountEntity account;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private OffsetDateTime createdTimestamp;
}