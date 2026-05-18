package com.fitcore.payment.dto;

import java.time.LocalDate;

public class PaymentResponseDTO {
    private Long id;
    private String invoiceId;
    private String payeeName;
    private String payeeType;
    private Double amount;
    private String paymentMethod;
    private Integer discountPercent;
    private Double finalAmount;
    private String status;
    private LocalDate paymentDate;
    private String notes;

    public PaymentResponseDTO() {
    }

    public PaymentResponseDTO(Long id, String invoiceId, String payeeName, String payeeType, Double amount,
                              String paymentMethod, Integer discountPercent, Double finalAmount, String status,
                              LocalDate paymentDate, String notes) {
        this.id = id;
        this.invoiceId = invoiceId;
        this.payeeName = payeeName;
        this.payeeType = payeeType;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.discountPercent = discountPercent;
        this.finalAmount = finalAmount;
        this.status = status;
        this.paymentDate = paymentDate;
        this.notes = notes;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(String invoiceId) {
        this.invoiceId = invoiceId;
    }

    public String getPayeeName() {
        return payeeName;
    }

    public void setPayeeName(String payeeName) {
        this.payeeName = payeeName;
    }

    public String getPayeeType() {
        return payeeType;
    }

    public void setPayeeType(String payeeType) {
        this.payeeType = payeeType;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public Integer getDiscountPercent() {
        return discountPercent;
    }

    public void setDiscountPercent(Integer discountPercent) {
        this.discountPercent = discountPercent;
    }

    public Double getFinalAmount() {
        return finalAmount;
    }

    public void setFinalAmount(Double finalAmount) {
        this.finalAmount = finalAmount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
