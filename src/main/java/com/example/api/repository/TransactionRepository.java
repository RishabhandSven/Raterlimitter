package com.example.api.repository;

import com.example.api.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    
    // This fetches a wallet's entire transaction history (both money sent and money received)
    List<Transaction> findBySenderWalletIdOrReceiverWalletId(Long senderId, Long receiverId);
}