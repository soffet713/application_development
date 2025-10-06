package com.todo.rails.elite.starter.code.error;

import com.todo.rails.elite.starter.code.model.Task;
import com.todo.rails.elite.starter.code.repository.TaskRepository;
import com.todo.rails.elite.starter.code.service.TaskService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ErrorHandlingTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    private Task sampleTask;

    @BeforeEach
    void setUp() {

        // Setup a consistent sample task for most tests
        sampleTask = new Task("Refactor Services", "Improve naming conventions.", false, LocalDate.now());
        sampleTask.setId(1L);
    }

    @Test
    void getTaskById_NotFound() {
        // TODO: Mock repository to simulate task not found
        // TODO: Assert that appropriate exception is thrown
        when(taskRepository.findById(99L)).thenReturn(Optional.empty());

        // Act & Assert
        Exception exception = assertThrows(RuntimeException.class, () -> taskService.findTaskById(99L));
        assertEquals("Task not found", exception.getMessage());
    }

    // TODO: Add more tests for other error scenarios
    @Test
    void findTaskByTitle_NotFound() {
        // Arrange
        when(taskRepository.findByTitle("NonExistentTask")).thenReturn(Optional.empty());

        // Act & Assert
        Exception exception = assertThrows(RuntimeException.class, () -> taskService.findTaskByTitle("NonExistentTask"));
        assertEquals("Task not found", exception.getMessage());
    }

    @Test
    void updateTask_TaskNotFound() {
        // Arrange
        Task updatePayload = new Task("NonExistentTask", "Details", false, LocalDate.now());
        when(taskRepository.findByTitle("NonExistentTask")).thenReturn(Optional.empty());

        // Act & Assert
        Exception exception = assertThrows(RuntimeException.class, () -> taskService.updateTask(updatePayload));
        assertEquals("Task not found", exception.getMessage());
        verify(taskRepository, never()).save(any(Task.class));
    }

    @Test
    void deleteTask_TaskNotFound() {
        // Arrange
        when(taskRepository.findByTitle(sampleTask.getTitle())).thenReturn(Optional.empty());

        // Act & Assert
        Exception exception = assertThrows(RuntimeException.class, () -> taskService.deleteTask(sampleTask));
        assertEquals("Task not found", exception.getMessage());
        verify(taskRepository, never()).delete(any(Task.class));
    }
}