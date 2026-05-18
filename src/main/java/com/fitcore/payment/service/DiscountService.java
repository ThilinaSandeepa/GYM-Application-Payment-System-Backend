package com.fitcore.payment.service;

import org.springframework.stereotype.Service;

import com.fitcore.payment.enums.MemberType;

@Service
public class DiscountService {

    public Integer getDefaultDiscount(MemberType memberType) {
        if (memberType == MemberType.PREMIUM) {
            return 10;
        }
        return 0;
    }
}
