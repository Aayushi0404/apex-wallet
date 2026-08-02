package com.fintech.apexwallet.service;

import com.fintech.apexwallet.entity.TransactionHistory;
import com.fintech.apexwallet.entity.UserAccount;
import com.fintech.apexwallet.repository.TransactionHistoryRepository;
import com.fintech.apexwallet.repository.UserAccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final UserAccountRepository accountRepository;
    private final TransactionHistoryRepository historyRepository;

    private void saveHistory(String sender, String receiver, BigDecimal amount, String status) {
        TransactionHistory history = new TransactionHistory();
        history.setSender(sender);
        history.setReceiver(receiver);
        history.setAmount(amount);
        history.setStatus(status);
        historyRepository.save(history);
    }

    @Transactional(noRollbackFor = RuntimeException.class)
    public void transferMoney(String senderUsername, String receiverUsername, BigDecimal amount) {
        
        // 1. Fetch Users
        UserAccount sender = accountRepository.findByUsername(senderUsername)
                .orElseThrow(() -> new RuntimeException("Sender not found!"));
                
        UserAccount receiver = accountRepository.findByUsername(receiverUsername)
                .orElseThrow(() -> new RuntimeException("Receiver not found!"));

        // 🛑 NEW SECURITY SHIELD: Check for Zero or Negative Amount!
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            saveHistory(senderUsername, receiverUsername, amount, "FAILED - INVALID/NEGATIVE AMOUNT");
            throw new RuntimeException("Amount must be greater than ZERO! Negative transfers are blocked.");
        }

        // 2. Check Balance
        if (amount.compareTo(sender.getBalance()) > 0) {
            saveHistory(senderUsername, receiverUsername, amount, "FAILED - INSUFFICIENT BALANCE");
            throw new RuntimeException("Insufficient balance!");
        }

        // 3. Deduct and Add
        sender.setBalance(sender.getBalance().subtract(amount));
        receiver.setBalance(receiver.getBalance().add(amount));

        // 4. Update Balances in DB
        accountRepository.save(sender);
        accountRepository.save(receiver);

        // 5. Save SUCCESS History
        saveHistory(senderUsername, receiverUsername, amount, "SUCCESS");
    }
}