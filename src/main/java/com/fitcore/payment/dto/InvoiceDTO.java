package com.fitcore.payment.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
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
}
