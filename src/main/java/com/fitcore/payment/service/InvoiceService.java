package com.fitcore.payment.service;

import com.fitcore.payment.dto.InvoiceDTO;
import com.fitcore.payment.model.Invoice;
import com.fitcore.payment.model.Payment;
import com.fitcore.payment.repository.InvoiceRepository;
import com.fitcore.payment.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class InvoiceService {

    @Autowired
    private InvoiceRepository invoiceRepository;

    @Autowired
    private PaymentRepository paymentRepository;

    public InvoiceDTO generateInvoice(Long paymentId) {
        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        Invoice invoice = new Invoice();
        invoice.setInvoiceNumber(payment.getInvoiceId());
        invoice.setPayment(payment);
        invoice.setGeneratedDate(LocalDate.now());
        invoice.setTotalAmount(payment.getFinalAmount());

        if (payment.getMember() != null) {
            invoice.setMemberName(payment.getMember().getName());
            invoice.setMemberType(payment.getMember().getMemberType().toString());
        } else {
            invoice.setMemberName(payment.getTrainer().getName());
            invoice.setMemberType("TRAINER");
        }

        Invoice saved = invoiceRepository.save(invoice);
        return mapToDTO(saved, payment);
    }

    public InvoiceDTO getInvoiceByPaymentId(Long paymentId) {
        Invoice invoice = invoiceRepository.findByPaymentId(paymentId)
                .orElseThrow(() -> new RuntimeException("Invoice not found"));
        return mapToDTO(invoice, invoice.getPayment());
    }

    public List<InvoiceDTO> getAllInvoices() {
        return invoiceRepository.findAll()
                .stream()
                .map(inv -> mapToDTO(inv, inv.getPayment()))
                .collect(Collectors.toList());
    }

    private InvoiceDTO mapToDTO(Invoice invoice, Payment payment) {
        InvoiceDTO dto = new InvoiceDTO();
        dto.setInvoiceNumber(invoice.getInvoiceNumber());
        dto.setPayeeName(invoice.getMemberName());
        dto.setPayeeType(invoice.getMemberType());
        dto.setOriginalAmount(payment.getAmount());
        dto.setDiscountPercent(payment.getDiscountPercent());
        Double discountAmount = payment.getAmount() * payment.getDiscountPercent() / 100.0;
        dto.setDiscountAmount(discountAmount);
        dto.setTotalPayable(payment.getFinalAmount());
        dto.setPaymentMethod(payment.getPaymentMethod().toString());
        dto.setPaymentStatus(payment.getStatus().toString());
        dto.setPaymentDate(payment.getPaymentDate());
        return dto;
    }

}
