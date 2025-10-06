package com.todo.rails.elite.starter.code.service;

import com.todo.rails.elite.starter.code.model.Task;
import com.todo.rails.elite.starter.code.repository.TaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
// write Unit Tests for Services. Use JUnit to write tests for TaskService methods like addTask(), updateTask(), and deleteTask().
public class TaskServiceTest {
    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    private Task sampleTask;
    private Task secondTask;

    @BeforeEach
    void setUp() {
        // Initializes mocks before each test
        MockitoAnnotations.openMocks(this);

        // Setup a consistent sample task for most tests
        sampleTask = new Task("Refactor Services", "Improve naming conventions.", false, LocalDate.now());
        sampleTask.setId(1L);

        secondTask = new Task("Write Documentation", "Create the final project report.", true, LocalDate.now().plusDays(2));
        secondTask.setId(2L);
    }

    // --- CREATE TASK TESTS ---

    @Test
    void createTask_Success() {
        // Arrange
        when(taskRepository.findByTitle(sampleTask.getTitle())).thenReturn(Optional.empty());
        when(taskRepository.save(sampleTask)).thenReturn(sampleTask);

        // Act
        Task result = taskService.createTask(sampleTask);

        // Assert
        assertNotNull(result);
        assertEquals(sampleTask.getTitle(), result.getTitle());
        verify(taskRepository, times(1)).save(sampleTask);
    }

    @Test
    void createTask_Failure_TaskAlreadyExists() {
        // Arrange
        when(taskRepository.findByTitle(sampleTask.getTitle())).thenReturn(Optional.of(sampleTask));

        // Act & Assert
        Exception exception = assertThrows(RuntimeException.class, () -> taskService.createTask(sampleTask));

        assertEquals("Task already exists", exception.getMessage());
        verify(taskRepository, never()).save(sampleTask);
    }

    // --- FIND TASK BY ID TESTS (New) ---

    @Test
    void findTaskById_Success() {
        // Arrange
        when(taskRepository.findById(1L)).thenReturn(Optional.of(sampleTask));

        // Act
        Task result = taskService.findTaskById(1L);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
    }

    @Test
    void findTaskById_Failure_NotFound() {
        // Arrange
        when(taskRepository.findById(99L)).thenReturn(Optional.empty());

        // Act & Assert
        Exception exception = assertThrows(RuntimeException.class, () -> taskService.findTaskById(99L));
        assertEquals("Task not found", exception.getMessage());
    }

    // --- FIND TASK BY TITLE TESTS (New) ---

    @Test
    void findTaskByTitle_Success() {
        // Arrange
        when(taskRepository.findByTitle("Refactor Services")).thenReturn(Optional.of(sampleTask));

        // Act
        Task result = taskService.findTaskByTitle("Refactor Services");

        // Assert
        assertNotNull(result);
        assertEquals("Refactor Services", result.getTitle());
    }

    @Test
    void findTaskByTitle_Failure_NotFound() {
        // Arrange
        when(taskRepository.findByTitle("NonExistentTask")).thenReturn(Optional.empty());

        // Act & Assert
        Exception exception = assertThrows(RuntimeException.class, () -> taskService.findTaskByTitle("NonExistentTask"));
        assertEquals("Task not found", exception.getMessage());
    }

    // --- RETRIEVE ALL TASKS TESTS (New) ---

    @Test
    void retrieveAllTasks_Success_ReturnsList() {
        // Arrange
        List<Task> mockTasks = Arrays.asList(sampleTask, secondTask);
        when(taskRepository.findAll()).thenReturn(mockTasks);

        // Act
        List<Task> result = taskService.retrieveAllTasks();

        // Assert
        assertFalse(result.isEmpty());
        assertEquals(2, result.size());
    }

    @Test
    void retrieveAllTasks_Success_ReturnsEmptyList() {
        // Arrange
        when(taskRepository.findAll()).thenReturn(Collections.emptyList());

        // Act
        List<Task> result = taskService.retrieveAllTasks();

        // Assert
        assertTrue(result.isEmpty());
    }

    // --- UPDATE TASK TESTS ---

    @Test
    void updateTask_Success() {
        // Arrange
        Task updatePayload = new Task("Refactor Services", "Completed refactoring.", true, LocalDate.now());
        updatePayload.setId(1L);

        // Mock the lookup: Find the original task
        when(taskRepository.findByTitle(updatePayload.getTitle())).thenReturn(Optional.of(sampleTask));

        // Mock the save: Return the task with the new state (the payload)
        when(taskRepository.save(any(Task.class))).thenReturn(updatePayload);

        // Act
        Task result = taskService.updateTask(updatePayload);

        // Assert
        assertNotNull(result);
        assertTrue(result.isCompleted());
        assertEquals("Completed refactoring.", result.getDescription());
        // Verify that save was called with the object that received the updates
        verify(taskRepository, times(1)).save(argThat(task -> task.isCompleted() && task.getDescription().equals("Completed refactoring.")));
    }

    @Test
    void updateTask_Failure_TaskNotFound() {
        // Arrange
        Task updatePayload = new Task("NonExistentTask", "Details", false, LocalDate.now());
        when(taskRepository.findByTitle("NonExistentTask")).thenReturn(Optional.empty());

        // Act & Assert
        Exception exception = assertThrows(RuntimeException.class, () -> taskService.updateTask(updatePayload));
        assertEquals("Task not found", exception.getMessage());
        verify(taskRepository, never()).save(any(Task.class));
    }

    // --- DELETE TASK TESTS ---

    @Test
    void deleteTask_Success() {
        // Arrange
        when(taskRepository.findByTitle(sampleTask.getTitle())).thenReturn(Optional.of(sampleTask));

        // Act
        taskService.deleteTask(sampleTask);

        // Assert
        verify(taskRepository, times(1)).delete(sampleTask);
    }

    @Test
    void deleteTask_Failure_TaskNotFound() {
        // Arrange
        when(taskRepository.findByTitle(sampleTask.getTitle())).thenReturn(Optional.empty());

        // Act & Assert
        Exception exception = assertThrows(RuntimeException.class, () -> taskService.deleteTask(sampleTask));
        assertEquals("Task not found", exception.getMessage());
        verify(taskRepository, never()).delete(any(Task.class));
    }

    // --- FILTERING/RETRIEVAL TESTS (New) ---

    @Test
    void retrievePendingTasks_Success() {
        // Arrange
        Task completedTask = new Task("Done", "Completed Task", true, LocalDate.now());
        Task pendingTask = new Task("Todo", "Pending Task", false, LocalDate.now());

        // Mock the dependency call
        doReturn(Arrays.asList(completedTask, pendingTask)).when(taskRepository).findAll();

        // Act
        List<Task> result = taskService.retrievePendingTasks();

        // Assert
        assertEquals(1, result.size());
        assertEquals("Todo", result.get(0).getTitle());
    }

    @Test
    void retrieveCompletedTasks_Success() {
        // Arrange
        Task completedTask = new Task("Done", "Completed Task", true, LocalDate.now());
        Task pendingTask = new Task("Todo", "Pending Task", false, LocalDate.now());

        // Mock the dependency call
        doReturn(Arrays.asList(completedTask, pendingTask)).when(taskRepository).findAll();

        // Act
        List<Task> result = taskService.retrieveCompletedTasks();

        // Assert
        assertEquals(1, result.size());
        assertEquals("Done", result.get(0).getTitle());
    }

    @Test
    void retrieveTasksDueToday_Success_FiltersCorrectly() {
        // Arrange
        LocalDate today = LocalDate.now();
        Task dueToday = new Task("Must Do", "Due today and pending", false, today);
        Task dueTomorrow = new Task("Next Day", "Pending, due tomorrow", false, today.plusDays(1));
        Task completedToday = new Task("Finished", "Completed, due today", true, today);

        // Mock the dependency call
        doReturn(Arrays.asList(dueToday, dueTomorrow, completedToday)).when(taskRepository).findAll();

        // Act
        List<Task> result = taskService.retrieveTasksDueToday();

        // Assert
        assertEquals(1, result.size());
        assertEquals("Must Do", result.get(0).getTitle());
        assertFalse(result.get(0).isCompleted());
    }
}

