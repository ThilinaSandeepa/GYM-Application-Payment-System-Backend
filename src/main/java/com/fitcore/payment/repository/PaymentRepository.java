package com.fitcore.payment.repository;

import com.fitcore.payment.model.Payment;
import com.fitcore.payment.enums.PaymentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {
    Optional<Payment> findByInvoiceId(String invoiceId);
    List<Payment> findByStatus(PaymentStatus status);

    @Query("SELECT MAX(CAST(SUBSTRING(p.invoiceId, 5) AS INTEGER)) FROM Payment p")
    Integer findMaxInvoiceNumber();

    @Query("SELECT p FROM Payment p WHERE " +
           "p.member.name LIKE %:keyword% OR " +
           "p.trainer.name LIKE %:keyword% OR " +
           "p.invoiceId LIKE %:keyword%")
    List<Payment> searchByKeyword(@Param("keyword") String keyword);
}
