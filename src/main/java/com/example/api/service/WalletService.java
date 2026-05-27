package com.example.api.service;

import com.example.api.model.Transaction;
import com.example.api.model.Wallet;
import com.example.api.repository.TransactionRepository;
import com.example.api.repository.WalletRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class WalletService {

    // Spring automatically injects these repositories into our service (Dependency Injection)
    private final WalletRepository walletRepository;
    private final TransactionRepository transactionRepository;

    public WalletService(WalletRepository walletRepository, TransactionRepository transactionRepository) {
        this.walletRepository = walletRepository;
        this.transactionRepository = transactionRepository;
    }

    // The @Transactional annotation ensures that if this method crashes halfway through, 
    // any database changes made so far are instantly undone (rolled back).
    @Transactional
    public void transferFunds(Long senderId, Long receiverId, BigDecimal amount) {
        
        // 1. Validation: You can't send 0 or negative money
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Transfer amount must be greater than zero.");
        }

        // 2. Fetch wallets using our PESSIMISTIC_WRITE lock to prevent race conditions
        Wallet sender = walletRepository.findByIdForUpdate(senderId)
                .orElseThrow(() -> new IllegalArgumentException("Sender wallet not found."));
                
        Wallet receiver = walletRepository.findByIdForUpdate(receiverId)
                .orElseThrow(() -> new IllegalArgumentException("Receiver wallet not found."));

        // 3. Business Rule: Check if sender has enough money
        if (sender.getBalance().compareTo(amount) < 0) {
            throw new IllegalStateException("Insufficient funds.");
        }

        // 4. Execute the transfer (Math)
        sender.setBalance(sender.getBalance().subtract(amount));
        receiver.setBalance(receiver.getBalance().add(amount));

        // 5. Save the updated wallets
        walletRepository.save(sender);
        walletRepository.save(receiver);

        // 6. Create the audit trail (Ledger)
        Transaction receipt = new Transaction();
        receipt.setSenderWallet(sender);
        receipt.setReceiverWallet(receiver);
        receipt.setAmount(amount);
        transactionRepository.save(receipt);
    }
}