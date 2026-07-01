package com.example.hotel.service;

import com.example.hotel.exception.PaymentFailedException;
import com.example.hotel.exception.ResourceNotFoundException;
import com.example.hotel.model.*;
import com.example.hotel.repository.InvoiceRepository;
import com.example.hotel.repository.PaymentRepository;
import com.example.hotel.repository.RefundHistoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.UUID;

@Service
public class BillingService {

    @Autowired
    private InvoiceRepository invoiceRepository;

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private RefundHistoryRepository refundHistoryRepository;

    @Autowired
    private BookingService bookingService;

    public Invoice createInvoice(Long bookingId, Long roomId, Double roomPrice, Integer numberOfNights, Double serviceFee) {
        Invoice invoice = new Invoice(bookingId, roomId, roomPrice, numberOfNights, serviceFee);
        invoice.setStatus(InvoiceStatus.DRAFT);
        return invoiceRepository.save(invoice);
    }

    public Invoice issueInvoice(Long invoiceId) {
        Invoice invoice = invoiceRepository.findById(invoiceId)
                .orElseThrow(() -> new ResourceNotFoundException("Invoice not found with id: " + invoiceId));
        invoice.setStatus(InvoiceStatus.ISSUED);
        invoice.setIssuedAt(LocalDateTime.now());
        invoice.setDueDate(LocalDateTime.now().plusDays(7));
        return invoiceRepository.save(invoice);
    }

    public Invoice getInvoiceById(Long invoiceId) {
        return invoiceRepository.findById(invoiceId)
                .orElseThrow(() -> new ResourceNotFoundException("Invoice not found with id: " + invoiceId));
    }

    public Invoice getInvoiceByBookingId(Long bookingId) {
        return invoiceRepository.findByBookingId(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Invoice not found for booking id: " + bookingId));
    }

    public List<Invoice> getInvoicesByStatus(InvoiceStatus status) {
        return invoiceRepository.findByStatus(status);
    }

    public Payment processPayment(Long invoiceId, Double amount, String paymentMethod) {
        Invoice invoice = getInvoiceById(invoiceId);

        if (amount < 0) {
            throw new PaymentFailedException("Payment amount must be positive");
        }

        if (amount > invoice.getTotalAmount()) {
            throw new PaymentFailedException("Payment amount exceeds invoice total");
        }

        Payment payment = new Payment(invoice, amount, paymentMethod);
        payment.setTransactionId(UUID.randomUUID().toString());
        payment.setStatus("CONFIRMED");
        payment = paymentRepository.save(payment);

        if (Math.abs(amount - invoice.getTotalAmount()) < 0.01) {
            invoice.setStatus(InvoiceStatus.PAID);
            invoice.setPaidAt(LocalDateTime.now());
            invoiceRepository.save(invoice);
        }

        return payment;
    }

    public List<Payment> getPaymentsByInvoiceId(Long invoiceId) {
        return paymentRepository.findByInvoiceId(invoiceId);
    }

    public RefundHistory processRefund(Long bookingId, Long invoiceId) {
        Booking booking = bookingService.getBookingById(bookingId);
        Invoice invoice = getInvoiceById(invoiceId);

        LocalDateTime now = LocalDateTime.now();
        long hoursUntilCheckIn = ChronoUnit.HOURS.between(now, booking.getCheckInDate().atStartOfDay());

        RefundHistory refund = new RefundHistory();
        refund.setBookingId(bookingId);
        refund.setReason("Booking cancellation");

        if (hoursUntilCheckIn > 48) {
            refund.setRefundPercentage(100.0);
            refund.setRefundAmount(invoice.getTotalAmount());
        } else if (hoursUntilCheckIn > 24) {
            refund.setRefundPercentage(50.0);
            refund.setRefundAmount(invoice.getTotalAmount() * 0.5);
        } else {
            throw new PaymentFailedException("Refund not allowed within 24 hours of check-in");
        }

        refund.setStatus("APPROVED");
        refund.setRefundDate(LocalDateTime.now());
        return refundHistoryRepository.save(refund);
    }

    public List<RefundHistory> getRefundsByBookingId(Long bookingId) {
        return refundHistoryRepository.findByBookingId(bookingId);
    }

    public void cancelInvoice(Long invoiceId) {
        Invoice invoice = getInvoiceById(invoiceId);
        invoice.setStatus(InvoiceStatus.CANCELLED);
        invoiceRepository.save(invoice);
    }
}
