package com.example.hotel.controller;

import com.example.hotel.model.HousekeepingTask;
import com.example.hotel.service.HousekeepingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/housekeeping/tasks")
public class HousekeepingController {

    @Autowired
    private HousekeepingService housekeepingService;

    @GetMapping
    public ResponseEntity<List<HousekeepingTask>> getAllTasks() {
        return ResponseEntity.ok(housekeepingService.getAllTasks());
    }

    @GetMapping("/room/{roomId}")
    public ResponseEntity<List<HousekeepingTask>> getTasksByRoom(@PathVariable Long roomId) {
        return ResponseEntity.ok(housekeepingService.getTasksByRoomId(roomId));
    }

    @GetMapping("/pending")
    public ResponseEntity<List<HousekeepingTask>> getPendingTasks() {
        return ResponseEntity.ok(housekeepingService.getPendingTasks());
    }

    @PostMapping
    public ResponseEntity<HousekeepingTask> createTask(@RequestBody HousekeepingTask task) {
        return ResponseEntity.status(HttpStatus.CREATED).body(housekeepingService.createTask(task));
    }

    @PutMapping("/{taskId}/complete")
    public ResponseEntity<HousekeepingTask> completeTask(@PathVariable Long taskId) {
        return ResponseEntity.ok(housekeepingService.completeTask(taskId));
    }

    @PutMapping("/{taskId}/status")
    public ResponseEntity<HousekeepingTask> updateTaskStatus(
            @PathVariable Long taskId,
            @RequestParam String status) {
        return ResponseEntity.ok(housekeepingService.updateTaskStatus(taskId, status));
    }

    @DeleteMapping("/{taskId}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long taskId) {
        housekeepingService.deleteTask(taskId);
        return ResponseEntity.noContent().build();
    }
}
