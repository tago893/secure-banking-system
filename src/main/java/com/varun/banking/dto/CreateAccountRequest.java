package com.varun.banking.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public class CreateAccountRequest {
    
    @NotNull
    private Integer timestamp;
    
    @NotNull
    @PositiveOrZero
    private Long initialDeposit;
    
    // Constructors
    public CreateAccountRequest() {}
    
    public CreateAccountRequest(Integer timestamp, Long initialDeposit) {
        this.timestamp = timestamp;
        this.initialDeposit = initialDeposit;
    }
    
    // Getters and Setters
    public Integer getTimestamp() { return timestamp; }
    public void setTimestamp(Integer timestamp) { this.timestamp = timestamp; }
    
    public Long getInitialDeposit() { return initialDeposit; }
    public void setInitialDeposit(Long initialDeposit) { this.initialDeposit = initialDeposit; }
}