package com.fitcore.payment.dto;

import java.time.LocalDate;

public class InvoiceDTO {
    private String invoiceNumber;
    private String payeeName;
    private String payeeType;
    private Double originalAmount;
    private Integer discountPercent;
    private Double discountAmount;
    private Double totalPayable;
    private String paymentMethod;
    private String paymentStatus;
    private LocalDate paymentDate;

    public InvoiceDTO() {
    }

    public InvoiceDTO(String invoiceNumber, String payeeName, String payeeType, Double originalAmount,
                      Integer discountPercent, Double discountAmount, Double totalPayable,
                      String paymentMethod, String paymentStatus, LocalDate paymentDate) {
        this.invoiceNumber = invoiceNumber;
        this.payeeName = payeeName;
        this.payeeType = payeeType;
        this.originalAmount = originalAmount;
        this.discountPercent = discountPercent;
        this.discountAmount = discountAmount;
        this.totalPayable = totalPayable;
        this.paymentMethod = paymentMethod;
        this.paymentStatus = paymentStatus;
        this.paymentDate = paymentDate;
    }

    public String getInvoiceNumber() {
        return invoiceNumber;
    }

    public void setInvoiceNumber(String invoiceNumber) {
        this.invoiceNumber = invoiceNumber;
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

    public Double getOriginalAmount() {
        return originalAmount;
    }

    public void setOriginalAmount(Double originalAmount) {
        this.originalAmount = originalAmount;
    }

    public Integer getDiscountPercent() {
        return discountPercent;
    }

    public void setDiscountPercent(Integer discountPercent) {
        this.discountPercent = discountPercent;
    }

    public Double getDiscountAmount() {
        return discountAmount;
    }

    public void setDiscountAmount(Double discountAmount) {
        this.discountAmount = discountAmount;
    }

    public Double getTotalPayable() {
        return totalPayable;
    }

    public void setTotalPayable(Double totalPayable) {
        this.totalPayable = totalPayable;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }
}
