package com.fintech.apexwallet.controller;

import com.fintech.apexwallet.dto.TransferRequest;
import com.fintech.apexwallet.dto.UserRequest;
import com.fintech.apexwallet.entity.UserAccount;
import com.fintech.apexwallet.repository.UserAccountRepository;
import com.fintech.apexwallet.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/wallet")
@RequiredArgsConstructor
public class WalletController {

    private final TransactionService transactionService;
    private final UserAccountRepository accountRepository;

    // API 1: Naya Account Banane Ke Liye (Ab DTO use kar raha hai)
    @PostMapping("/create")
    public String createAccount(@RequestBody UserRequest request) {
        UserAccount newUser = new UserAccount();
        newUser.setUsername(request.getUsername());
        newUser.setEmail(request.getEmail());
        newUser.setBalance(request.getBalance());
        
        accountRepository.save(newUser);
        return "Account successfully created for: " + request.getUsername();
    }

    // API 2: Paisa Transfer Karne Ke Liye (Ab URL parameters ki jagah safe JSON/DTO use kar raha hai)
    @PostMapping("/transfer")
    public String transferMoney(@RequestBody TransferRequest request) {
        
        transactionService.transferMoney(
                request.getSender(), 
                request.getReceiver(), 
                request.getAmount()
        );
        
        return "Success! Transferred ₹" + request.getAmount() + 
               " from " + request.getSender() + " to " + request.getReceiver();
    }
}