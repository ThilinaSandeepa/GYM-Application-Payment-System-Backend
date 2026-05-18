package com.fitcore.payment.service;

import com.fitcore.payment.enums.MemberType;
import com.fitcore.payment.model.Discount;
import com.fitcore.payment.repository.DiscountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DiscountService {

    @Autowired
    private DiscountRepository discountRepository;

    public Integer getDefaultDiscount(MemberType memberType) {
        return discountRepository.findByMemberType(memberType)
                .map(Discount::getDefaultDiscount)
                .orElse(memberType == MemberType.PREMIUM ? 10 : 0);
    }

    public Long getActiveDiscountCount() {
        return discountRepository.countByIsActiveTrue();
    }

}
