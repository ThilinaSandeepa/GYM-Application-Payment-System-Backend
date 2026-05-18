package com.fitcore.payment.model;

import com.fitcore.payment.enums.MemberType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "discounts")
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

    public Discount() {
    }

    public Discount(Long id, MemberType memberType, Integer defaultDiscount, Boolean isActive) {
        this.id = id;
        this.memberType = memberType;
        this.defaultDiscount = defaultDiscount;
        this.isActive = isActive;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public MemberType getMemberType() {
        return memberType;
    }

    public void setMemberType(MemberType memberType) {
        this.memberType = memberType;
    }

    public Integer getDefaultDiscount() {
        return defaultDiscount;
    }

    public void setDefaultDiscount(Integer defaultDiscount) {
        this.defaultDiscount = defaultDiscount;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean active) {
        this.isActive = active;
    }

}
