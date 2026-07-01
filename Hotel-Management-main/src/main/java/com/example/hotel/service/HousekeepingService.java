package com.example.hotel.service;

import com.example.hotel.exception.ResourceNotFoundException;
import com.example.hotel.model.HousekeepingTask;
import com.example.hotel.repository.HousekeepingTaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class HousekeepingService {

    @Autowired
    private HousekeepingTaskRepository taskRepository;

    public HousekeepingTask createTask(HousekeepingTask task) {
        return taskRepository.save(task);
    }

    public List<HousekeepingTask> getTasksByRoomId(Long roomId) {
        return taskRepository.findByRoomId(roomId);
    }

    public List<HousekeepingTask> getPendingTasks() {
        return taskRepository.findByStatus("PENDING");
    }

    public HousekeepingTask completeTask(Long taskId) {
        HousekeepingTask task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + taskId));
        task.setStatus("COMPLETED");
        task.setCompletedAt(LocalDateTime.now());
        return taskRepository.save(task);
    }

    public HousekeepingTask updateTaskStatus(Long taskId, String status) {
        HousekeepingTask task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + taskId));
        task.setStatus(status);
        return taskRepository.save(task);
    }

    public List<HousekeepingTask> getAllTasks() {
        return taskRepository.findAll();
    }

    public void deleteTask(Long taskId) {
        HousekeepingTask task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + taskId));
        taskRepository.delete(task);
    }
}
