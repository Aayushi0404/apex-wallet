package com.fintech.apexwallet.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data // Ye Lombok ka magic hai, isse Getters/Setters khud ban jayenge
public class UserRequest {
    private String username;
    private String email;
    private BigDecimal balance;
}