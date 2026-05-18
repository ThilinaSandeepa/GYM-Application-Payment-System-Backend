package com.fitcore.payment.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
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
}
