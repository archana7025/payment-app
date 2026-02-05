package com.bank.consumerservice.dto;

public class PaymentResponse {
    private Long id;
    private String fromAccount;
    private String toAccount;
    private Double amount;
    private String note;
    private String status;

    // Default constructor
    public PaymentResponse() {}

    // Getters and Setters (MUST HAVE THESE!)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFromAccount() { return fromAccount; }
    public void setFromAccount(String fromAccount) { this.fromAccount = fromAccount; }

    public String getToAccount() { return toAccount; }
    public void setToAccount(String toAccount) { this.toAccount = toAccount; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }

    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "PaymentResponse{id=" + id + ", fromAccount='" + fromAccount + 
               "', toAccount='" + toAccount + "', amount=" + amount + 
               ", status='" + status + "', note='" + note + "'}";
    }
}
