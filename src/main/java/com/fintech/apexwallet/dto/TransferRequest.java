package com.fintech.apexwallet.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class TransferRequest {
    private String sender;
    private String receiver;
    private BigDecimal amount;
}