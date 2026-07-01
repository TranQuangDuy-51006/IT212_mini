package com.example.hotel.service;

import com.example.hotel.exception.ResourceNotFoundException;
import com.example.hotel.model.Room;
import com.example.hotel.model.RoomStatus;
import com.example.hotel.repository.RoomRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class RoomServiceTest {

    @Mock
    private RoomRepository roomRepository;

    @InjectMocks
    private RoomService roomService;

    private Room room;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        room = new Room("101", "SINGLE", 100.0, 1);
        room.setId(1L);
    }

    @Test
    void testCreateRoom_Success() {
        when(roomRepository.save(any(Room.class))).thenReturn(room);

        Room result = roomService.createRoom(room);

        assertNotNull(result);
        assertEquals(RoomStatus.AVAILABLE, result.getStatus());
        verify(roomRepository, times(1)).save(room);
    }

    @Test
    void testGetRoomById_Success() {
        when(roomRepository.findById(1L)).thenReturn(Optional.of(room));

        Room result = roomService.getRoomById(1L);

        assertNotNull(result);
        assertEquals("101", result.getRoomNumber());
        verify(roomRepository, times(1)).findById(1L);
    }

    @Test
    void testGetRoomById_NotFound_ThrowsException() {
        when(roomRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> roomService.getRoomById(999L));
    }

    @Test
    void testUpdateRoomStatus_Success() {
        when(roomRepository.findById(1L)).thenReturn(Optional.of(room));
        when(roomRepository.save(any(Room.class))).thenReturn(room);

        Room result = roomService.updateRoomStatus(1L, RoomStatus.OCCUPIED);

        assertEquals(RoomStatus.OCCUPIED, result.getStatus());
        verify(roomRepository, times(1)).save(room);
    }

    @Test
    void testGetAllRooms_Success() {
        List<Room> rooms = new ArrayList<>();
        rooms.add(room);
        when(roomRepository.findAll()).thenReturn(rooms);

        List<Room> result = roomService.getAllRooms();

        assertEquals(1, result.size());
        verify(roomRepository, times(1)).findAll();
    }

    @Test
    void testFindAvailableRooms_Success() {
        List<Room> rooms = new ArrayList<>();
        rooms.add(room);
        LocalDate checkIn = LocalDate.now().plusDays(1);
        LocalDate checkOut = LocalDate.now().plusDays(3);

        when(roomRepository.findAvailableRooms(checkIn, checkOut)).thenReturn(rooms);

        List<Room> result = roomService.findAvailableRooms(checkIn, checkOut);

        assertEquals(1, result.size());
        verify(roomRepository, times(1)).findAvailableRooms(checkIn, checkOut);
    }

    @Test
    void testDeleteRoom_Success() {
        when(roomRepository.findById(1L)).thenReturn(Optional.of(room));

        roomService.deleteRoom(1L);

        verify(roomRepository, times(1)).delete(room);
    }
}
