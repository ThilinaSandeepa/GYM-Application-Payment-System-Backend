package com.fitcore.payment.controller;

import com.fitcore.payment.dto.InvoiceDTO;
import com.fitcore.payment.service.InvoiceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/invoices")
@CrossOrigin(origins = {"http://localhost:5500", "http://127.0.0.1:5500"})
@Tag(name = "Invoices", description = "Invoice Management APIs")
public class InvoiceController {

    @Autowired
    private InvoiceService invoiceService;

    @PostMapping("/payment/{paymentId}")
    @Operation(summary = "Generate invoice for payment")
    public ResponseEntity<InvoiceDTO> generateInvoice(@PathVariable Long paymentId) {
        InvoiceDTO invoice = invoiceService.generateInvoice(paymentId);
        return ResponseEntity.status(HttpStatus.CREATED).body(invoice);
    }

    @GetMapping
    @Operation(summary = "Get all invoices")
    public ResponseEntity<List<InvoiceDTO>> getAllInvoices() {
        List<InvoiceDTO> invoices = invoiceService.getAllInvoices();
        return ResponseEntity.ok(invoices);
    }

    @GetMapping("/payment/{paymentId}")
    @Operation(summary = "Get invoice by payment ID")
    public ResponseEntity<InvoiceDTO> getInvoiceByPaymentId(@PathVariable Long paymentId) {
        InvoiceDTO invoice = invoiceService.getInvoiceByPaymentId(paymentId);
        return ResponseEntity.ok(invoice);
    }

}
