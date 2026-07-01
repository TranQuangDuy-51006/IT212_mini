package com.example.hotel.controller;

import com.example.hotel.model.Invoice;
import com.example.hotel.model.Payment;
import com.example.hotel.model.RefundHistory;
import com.example.hotel.service.BillingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/billing")
public class BillingController {

    @Autowired
    private BillingService billingService;

    @PostMapping("/invoices")
    public ResponseEntity<Invoice> createInvoice(
            @RequestParam Long bookingId,
            @RequestParam Long roomId,
            @RequestParam Double roomPrice,
            @RequestParam Integer numberOfNights,
            @RequestParam(required = false) Double serviceFee) {
        Invoice invoice = billingService.createInvoice(bookingId, roomId, roomPrice, numberOfNights, serviceFee);
        return ResponseEntity.status(HttpStatus.CREATED).body(invoice);
    }

    @GetMapping("/invoices/{invoiceId}")
    public ResponseEntity<Invoice> getInvoice(@PathVariable Long invoiceId) {
        return ResponseEntity.ok(billingService.getInvoiceById(invoiceId));
    }

    @GetMapping("/invoices/booking/{bookingId}")
    public ResponseEntity<Invoice> getInvoiceByBooking(@PathVariable Long bookingId) {
        return ResponseEntity.ok(billingService.getInvoiceByBookingId(bookingId));
    }

    @PutMapping("/invoices/{invoiceId}/issue")
    public ResponseEntity<Invoice> issueInvoice(@PathVariable Long invoiceId) {
        return ResponseEntity.ok(billingService.issueInvoice(invoiceId));
    }

    @PutMapping("/invoices/{invoiceId}/cancel")
    public ResponseEntity<Void> cancelInvoice(@PathVariable Long invoiceId) {
        billingService.cancelInvoice(invoiceId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/payments")
    public ResponseEntity<Payment> processPayment(
            @RequestParam Long invoiceId,
            @RequestParam Double amount,
            @RequestParam String paymentMethod) {
        Payment payment = billingService.processPayment(invoiceId, amount, paymentMethod);
        return ResponseEntity.status(HttpStatus.CREATED).body(payment);
    }

    @GetMapping("/payments/invoice/{invoiceId}")
    public ResponseEntity<List<Payment>> getPaymentsByInvoice(@PathVariable Long invoiceId) {
        return ResponseEntity.ok(billingService.getPaymentsByInvoiceId(invoiceId));
    }

    @PostMapping("/refunds")
    public ResponseEntity<RefundHistory> processRefund(
            @RequestParam Long bookingId,
            @RequestParam Long invoiceId) {
        RefundHistory refund = billingService.processRefund(bookingId, invoiceId);
        return ResponseEntity.status(HttpStatus.CREATED).body(refund);
    }

    @GetMapping("/refunds/booking/{bookingId}")
    public ResponseEntity<List<RefundHistory>> getRefundsByBooking(@PathVariable Long bookingId) {
        return ResponseEntity.ok(billingService.getRefundsByBookingId(bookingId));
    }
}
