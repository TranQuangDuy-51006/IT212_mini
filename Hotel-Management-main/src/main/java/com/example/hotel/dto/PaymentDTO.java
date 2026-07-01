package com.example.hotel.dto;

public class PaymentDTO {
    private Long id;
    private Long invoiceId;
    private Double amount;
    private String paymentMethod;
    private String status;

    // Constructors, Getters, Setters
    public PaymentDTO() {}

    public PaymentDTO(Long id, Long invoiceId, Double amount, String paymentMethod, String status) {
        this.id = id;
        this.invoiceId = invoiceId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getInvoiceId() { return invoiceId; }
    public void setInvoiceId(Long invoiceId) { this.invoiceId = invoiceId; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }

    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
