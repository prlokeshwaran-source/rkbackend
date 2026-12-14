package com.rksolutions.wallet.repository;

import com.rksolutions.wallet.entity.Wallet;
import com.rksolutions.wallet.entity.WalletTransaction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WalletTransactionRepository extends MongoRepository<WalletTransaction, Long> {
    @Query("{'wallet.$id': ?0}")
    List<WalletTransaction> findByWalletId(Long walletId);

    @Query("{'wallet.$id': ?0}")
    Page<WalletTransaction> findByWalletId(Long walletId, Pageable pageable);
}
