package com.fitcore.payment.dto;

import com.fitcore.payment.enums.PayeeType;
import com.fitcore.payment.enums.PaymentMethod;
import com.fitcore.payment.enums.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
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
}
