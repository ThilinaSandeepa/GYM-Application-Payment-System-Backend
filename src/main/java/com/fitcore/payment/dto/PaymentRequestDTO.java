package com.fitcore.payment.dto;

import java.time.LocalDate;

import com.fitcore.payment.enums.PayeeType;
import com.fitcore.payment.enums.PaymentMethod;
import com.fitcore.payment.enums.PaymentStatus;

public class PaymentRequestDTO {
    private Long memberId;
    private Long trainerId;
    private PayeeType payeeType;
    private Double amount;
    private PaymentMethod paymentMethod;
    private Integer discountPercent;
    private PaymentStatus status;
    private LocalDate paymentDate;
    private String notes;

    public PaymentRequestDTO() {
    }

    public PaymentRequestDTO(Long memberId, Long trainerId, PayeeType payeeType, Double amount,
                             PaymentMethod paymentMethod, Integer discountPercent, PaymentStatus status,
                             LocalDate paymentDate, String notes) {
        this.memberId = memberId;
        this.trainerId = trainerId;
        this.payeeType = payeeType;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.discountPercent = discountPercent;
        this.status = status;
        this.paymentDate = paymentDate;
        this.notes = notes;
    }

    public Long getMemberId() {
        return memberId;
    }

    public void setMemberId(Long memberId) {
        this.memberId = memberId;
    }

    public Long getTrainerId() {
        return trainerId;
    }

    public void setTrainerId(Long trainerId) {
        this.trainerId = trainerId;
    }

    public PayeeType getPayeeType() {
        return payeeType;
    }

    public void setPayeeType(PayeeType payeeType) {
        this.payeeType = payeeType;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public Integer getDiscountPercent() {
        return discountPercent;
    }

    public void setDiscountPercent(Integer discountPercent) {
        this.discountPercent = discountPercent;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentStatus status) {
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
