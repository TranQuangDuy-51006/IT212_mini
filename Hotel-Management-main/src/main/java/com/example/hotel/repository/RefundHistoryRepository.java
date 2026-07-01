package com.example.hotel.repository;

import com.example.hotel.model.RefundHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RefundHistoryRepository extends JpaRepository<RefundHistory, Long> {
    List<RefundHistory> findByBookingId(Long bookingId);
    List<RefundHistory> findByStatus(String status);
}
