package com.rksolutions.wallet.repository;

import com.rksolutions.wallet.entity.Wallet;
import com.rksolutions.user.entity.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface WalletRepository extends MongoRepository<Wallet, Long> {
    @Query("{'user.$id': ?0}")
    Optional<Wallet> findByUserId(Long userId);

    Optional<Wallet> findByUser(User user);

    @Query(value = "{'user.$id': ?0}", exists = true)
    boolean existsByUserId(Long userId);
}
