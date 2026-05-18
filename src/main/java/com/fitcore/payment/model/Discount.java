package com.fitcore.payment.model;

import com.fitcore.payment.enums.MemberType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "discounts")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Discount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, unique = true)
    private MemberType memberType;

    @Column(nullable = false)
    private Integer defaultDiscount;

    @Column(nullable = false)
    private Boolean isActive;

}
