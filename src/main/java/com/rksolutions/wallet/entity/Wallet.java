package com.rksolutions.wallet.entity;

import com.rksolutions.common.entity.BaseEntity;
import com.rksolutions.user.entity.User;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DBRef;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@org.springframework.data.mongodb.core.mapping.Document(collection = "wallets")
@Data
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
public class Wallet extends BaseEntity {

    @org.springframework.data.mongodb.core.mapping.DBRef
    private User user;

    private BigDecimal balance = BigDecimal.ZERO;

    private BigDecimal totalMembershipEarnings = BigDecimal.ZERO;

    private BigDecimal totalHandbookEarnings = BigDecimal.ZERO;

    private BigDecimal totalBonus = BigDecimal.ZERO;
}
