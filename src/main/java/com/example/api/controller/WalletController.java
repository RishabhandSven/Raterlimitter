package com.example.api.controller;

import com.example.api.dto.TransferRequest;
import com.example.api.service.WalletService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/wallets")
public class WalletController {

    private final WalletService walletService;

    // Spring injects the Service we wrote earlier
    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }

    @PostMapping("/transfer")
    public ResponseEntity<String> transferFunds(@RequestBody TransferRequest request) {
        try {
            walletService.transferFunds(
                request.getSenderId(), 
                request.getReceiverId(), 
                request.getAmount()
            );
            return ResponseEntity.ok("Transfer successful.");
            
        } catch (IllegalArgumentException | IllegalStateException e) {
            // If validation fails or funds are insufficient, return a 400 error
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            // If the database crashes, return a 500 error
            return ResponseEntity.internalServerError().body("An unexpected error occurred.");
        }
    }
}