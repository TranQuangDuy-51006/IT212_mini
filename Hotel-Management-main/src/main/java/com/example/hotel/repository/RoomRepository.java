package com.example.hotel.repository;

import com.example.hotel.model.Room;
import com.example.hotel.model.RoomStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {
    List<Room> findByStatus(RoomStatus status);

    @Query("SELECT r FROM Room r WHERE r.status = 'AVAILABLE' " +
           "AND r.id NOT IN (" +
           "  SELECT DISTINCT b.roomId FROM Booking b " +
           "  WHERE (b.checkInDate < :checkOutDate AND b.checkOutDate > :checkInDate) " +
           "  AND b.status != 'CANCELLED'" +
           ")")
    List<Room> findAvailableRooms(@Param("checkInDate") LocalDate checkInDate,
                                   @Param("checkOutDate") LocalDate checkOutDate);
}
