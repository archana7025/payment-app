package com.bank.paymentcommon.dto;

public class PaymentResponse {
    private Long id;
    private String fromAccount;
    private String toAccount;
    private double amount;
    private String note;
    private String status;

    // Constructor
    public PaymentResponse(Long id, String fromAccount, String toAccount, 
                          double amount, String note, String status) {
        this.id = id;
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
        this.amount = amount;
        this.note = note;
        this.status = status;
    }

    // Getters
    public Long getId() { return id; }
    public String getFromAccount() { return fromAccount; }
    public String getToAccount() { return toAccount; }
    public double getAmount() { return amount; }
    public String getNote() { return note; }
    public String getStatus() { return status; }
}