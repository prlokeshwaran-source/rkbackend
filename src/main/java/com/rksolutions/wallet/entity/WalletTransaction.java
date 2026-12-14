package com.rksolutions.wallet.entity;

import com.rksolutions.common.entity.BaseEntity;
import com.rksolutions.common.enums.ReferenceType;
import com.rksolutions.common.enums.TransactionType;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DBRef;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@org.springframework.data.mongodb.core.mapping.Document(collection = "wallet_transactions")
@Data
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
public class WalletTransaction extends BaseEntity {

    @org.springframework.data.mongodb.core.mapping.DBRef
    private Wallet wallet;

    private TransactionType transactionType;

    private BigDecimal amount = BigDecimal.ZERO;

    private ReferenceType referenceType;

    private Long referenceId;

    private String description;
}
