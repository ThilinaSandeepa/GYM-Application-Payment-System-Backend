package com.fitcore.payment.repository;

import com.fitcore.payment.model.Discount;
import com.fitcore.payment.enums.MemberType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DiscountRepository extends JpaRepository<Discount, Long> {
    Optional<Discount> findByMemberType(MemberType memberType);
    Long countByIsActiveTrue();
}
