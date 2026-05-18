package com.fitcore.payment.service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fitcore.payment.dto.PaymentRequestDTO;
import com.fitcore.payment.dto.PaymentResponseDTO;
import com.fitcore.payment.enums.PaymentStatus;
import com.fitcore.payment.exception.ResourceNotFoundException;
import com.fitcore.payment.model.Member;
import com.fitcore.payment.model.Payment;
import com.fitcore.payment.model.Trainer;
import com.fitcore.payment.repository.MemberRepository;
import com.fitcore.payment.repository.PaymentRepository;
import com.fitcore.payment.repository.TrainerRepository;


@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private MemberRepository memberRepository;

    @Autowired
    private TrainerRepository trainerRepository;

    @Autowired
    private DiscountService discountService;

    public PaymentResponseDTO createPayment(PaymentRequestDTO dto) {
        Payment payment = new Payment();
        payment.setInvoiceId(generateInvoiceId());

        if (dto.getMemberId() != null) {
            Member member = memberRepository.findById(dto.getMemberId())
                    .orElseThrow(() -> new ResourceNotFoundException("Member not found"));
            payment.setMember(member);

            Integer discount = dto.getDiscountPercent() != null ?
                    dto.getDiscountPercent() :
                    discountService.getDefaultDiscount(member.getMemberType());
            payment.setDiscountPercent(discount);
        } else if (dto.getTrainerId() != null) {
            Trainer trainer = trainerRepository.findById(dto.getTrainerId())
                    .orElseThrow(() -> new ResourceNotFoundException("Trainer not found"));
            payment.setTrainer(trainer);
            payment.setDiscountPercent(0);
        }

        payment.setPayeeType(dto.getPayeeType());
        payment.setAmount(dto.getAmount());
        payment.setPaymentMethod(dto.getPaymentMethod());
        payment.setStatus(dto.getStatus());
        payment.setPaymentDate(dto.getPaymentDate());
        payment.setNotes(dto.getNotes());

        Double finalAmount = calculateFinalAmount(dto.getAmount(), payment.getDiscountPercent());
        payment.setFinalAmount(finalAmount);

        Payment saved = paymentRepository.save(payment);
        return mapToResponseDTO(saved);
    }

    public List<PaymentResponseDTO> getAllPayments() {
        return paymentRepository.findAll()
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    public PaymentResponseDTO getPaymentById(Long id) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found with id: " + id));
        return mapToResponseDTO(payment);
    }

    public PaymentResponseDTO updatePayment(Long id, PaymentRequestDTO dto) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found with id: " + id));

        payment.setAmount(dto.getAmount());
        payment.setPaymentMethod(dto.getPaymentMethod());
        payment.setDiscountPercent(dto.getDiscountPercent());
        payment.setStatus(dto.getStatus());
        payment.setNotes(dto.getNotes());

        Double finalAmount = calculateFinalAmount(dto.getAmount(), dto.getDiscountPercent());
        payment.setFinalAmount(finalAmount);

        Payment updated = paymentRepository.save(payment);
        return mapToResponseDTO(updated);
    }

    public void deletePayment(Long id) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found with id: " + id));
        paymentRepository.delete(payment);
    }

    public List<PaymentResponseDTO> searchPayments(String keyword) {
        return paymentRepository.searchByKeyword(keyword)
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    public List<PaymentResponseDTO> getPaymentsByStatus(PaymentStatus status) {
        return paymentRepository.findByStatus(status)
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    public Map<String, Object> getSummaryStats() {
        List<Payment> allPayments = paymentRepository.findAll();
        Double totalRevenue = allPayments.stream()
                .map(Payment::getFinalAmount)
                .reduce(0.0, Double::sum);
        Long paidCount = allPayments.stream()
                .filter(p -> p.getStatus() == PaymentStatus.PAID)
                .count();
        Long pendingCount = allPayments.stream()
                .filter(p -> p.getStatus() == PaymentStatus.PENDING)
                .count();
        Long discountedCount = allPayments.stream()
                .filter(p -> p.getDiscountPercent() > 0)
                .count();

        return Map.of(
                "totalRevenue", totalRevenue,
                "paidCount", paidCount,
                "pendingCount", pendingCount,
                "discountedCount", discountedCount
        );
    }

    private String generateInvoiceId() {
        Integer maxNum = paymentRepository.findMaxInvoiceNumber();
        int nextNum = (maxNum != null ? maxNum : 0) + 1;
        return String.format("INV-%03d", nextNum);
    }

    private Double calculateFinalAmount(Double amount, Integer discountPercent) {
        return amount - (amount * discountPercent / 100.0);
    }

    private PaymentResponseDTO mapToResponseDTO(Payment payment) {
        PaymentResponseDTO dto = new PaymentResponseDTO();
        dto.setId(payment.getId());
        dto.setInvoiceId(payment.getInvoiceId());
        dto.setPayeeName(payment.getMember() != null ?
                payment.getMember().getName() : payment.getTrainer().getName());
        dto.setPayeeType(payment.getPayeeType().toString());
        dto.setAmount(payment.getAmount());
        dto.setPaymentMethod(payment.getPaymentMethod().toString());
        dto.setDiscountPercent(payment.getDiscountPercent());
        dto.setFinalAmount(payment.getFinalAmount());
        dto.setStatus(payment.getStatus().toString());
        dto.setPaymentDate(payment.getPaymentDate());
        dto.setNotes(payment.getNotes());
        return dto;
    }

}
