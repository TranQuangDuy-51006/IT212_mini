package com.example.hotel.dto;

public class InvoiceDTO {
    private Long id;
    private Long bookingId;
    private Long roomId;
    private Double totalAmount;
    private String status;

    // Constructors, Getters, Setters
    public InvoiceDTO() {}

    public InvoiceDTO(Long id, Long bookingId, Long roomId, Double totalAmount, String status) {
        this.id = id;
        this.bookingId = bookingId;
        this.roomId = roomId;
        this.totalAmount = totalAmount;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getBookingId() { return bookingId; }
    public void setBookingId(Long bookingId) { this.bookingId = bookingId; }

    public Long getRoomId() { return roomId; }
    public void setRoomId(Long roomId) { this.roomId = roomId; }

    public Double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(Double totalAmount) { this.totalAmount = totalAmount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
