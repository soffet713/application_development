package com.todo.rails.elite.starter.code.controller;

import com.todo.rails.elite.starter.code.model.Task;
import com.todo.rails.elite.starter.code.service.TaskService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TaskController.class)
@WithMockUser(roles = {"ADMIN"})
class TaskControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TaskService taskService;

    private Task sampleTask;
    private Long taskId = 1L;

    @BeforeEach
    void setUp() {
        // TODO: Initialize mocks
        // TODO: Initialize sampleTask object
        sampleTask = new Task("Test Task", "Test Description", false, LocalDate.now().plusDays(1));
        sampleTask.setId(taskId);
    }

    @Test
    void getAllTasks_Success() throws Exception {
        // TODO: Mock taskService.getAllTasks() to return a list
        // TODO: Perform GET request to /api/tasks/all
        // TODO: Assert response status and JSON content
        List<Task> allTasks = Arrays.asList(sampleTask, new Task("Task 2", "Desc 2", true, LocalDate.now()));

        // Mock the service call to return the list
        when(taskService.retrieveAllTasks()).thenReturn(allTasks);

        mockMvc.perform(get("/api/tasks/all"))
                .andExpect(status().isOk()) // Expect HTTP 200 OK
                .andExpect(content().contentType(MediaType.APPLICATION_JSON)) // Check Content-Type
                .andExpect(jsonPath("$.size()").value(allTasks.size())) // Check list size
                .andExpect(jsonPath("$[0].title").value(sampleTask.getTitle())); // Check first item's title

        // Verify the service method was called once
        verify(taskService, times(1)).retrieveAllTasks();
    }

    @Test
    void getAllTasks_NotFound() throws Exception {
        // Mock the service call to throw an exception (simulating not found/empty)
        when(taskService.retrieveAllTasks()).thenThrow(new RuntimeException());

        mockMvc.perform(get("/api/tasks/all"))
                .andExpect(status().isNotFound()); // Expect HTTP 404 Not Found

        verify(taskService, times(1)).retrieveAllTasks();
    }

    @Test
    void getTaskById_Success() throws Exception {
        // Mock the service call to return the sample task
        when(taskService.findTaskById(taskId)).thenReturn(sampleTask);

        mockMvc.perform(get("/api/tasks/{id}", taskId))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(taskId))
                .andExpect(jsonPath("$.title").value(sampleTask.getTitle()));
    }

    @Test
    void getTaskById_NotFound() throws Exception {
        // Mock the service call to throw an exception
        when(taskService.findTaskById(taskId)).thenThrow(new RuntimeException());

        mockMvc.perform(get("/api/tasks/{id}", taskId))
                .andExpect(status().isNotFound());
    }

    // TODO: Add more test cases for createTask, updateTask, deleteTask

    @Test
    void addTask_RedirectSuccess() throws Exception {
        Task newTask = new Task("New Task", "New Desc", false, LocalDate.now().plusDays(5));

        // Mock the service call to return the created task (with ID)
        when(taskService.createTask(any(Task.class))).thenReturn(sampleTask);

        mockMvc.perform(post("/api/tasks/add")
                        // NOTE: @ModelAttribute mapping uses form parameters, not JSON body
                        .param("title", newTask.getTitle())
                        .param("description", newTask.getDescription())
                        .param("completed", String.valueOf(newTask.isCompleted()))
                        .param("dueDate", newTask.getDueDate().toString()) // Pass date as string
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                        .with(csrf()))
                .andExpect(status().is3xxRedirection()); // Expect redirect status (302 or 303)

        // Verify the service method was called
        verify(taskService, times(1)).createTask(any(Task.class));
    }

    // Testing the /complete/{id} endpoint
    @Test
    void completeTask_Success() throws Exception {
        // Mock findTaskById to return the task
        when(taskService.findTaskById(taskId)).thenReturn(sampleTask);

        // Mock updateTask to return the updated task
        Task completedTask = new Task(sampleTask.getTitle(), sampleTask.getDescription(), true, sampleTask.getDueDate());
        completedTask.setId(taskId);
        when(taskService.updateTask(any(Task.class))).thenReturn(completedTask);

        mockMvc.perform(post("/api/tasks/complete/{id}", taskId).with(csrf()))
                .andExpect(status().is3xxRedirection()); // Expect redirect to homepage ("/")

        // Verify find and update were called
        verify(taskService, times(1)).findTaskById(taskId);
        verify(taskService, times(1)).updateTask(any(Task.class));
    }

// -----------------------------------------------------------------------------
// DELETE MAPPING TEST
// -----------------------------------------------------------------------------

    @Test
    void deleteTask_Success() throws Exception {
        // Mock the service to return the task before deletion
        when(taskService.findTaskById(taskId)).thenReturn(sampleTask);

        // Mock the service call for deletion (it returns void)
        doNothing().when(taskService).deleteTask(any(Task.class));

        // Use the DELETE method
        mockMvc.perform(delete("/api/tasks/delete/{id}", taskId).with(csrf())) // NOTE: Controller uses @RequestMapping(value="/delete/{id}", method = RequestMethod.DELETE)
                // but the URL in the perform() call uses GET.
                // We'll treat it as a proper DELETE request for robustness.
                .andExpect(status().is3xxRedirection()); // Expect redirect to homepage ("/")

        // Verify the service methods were called
        verify(taskService, times(1)).findTaskById(taskId);
        verify(taskService, times(1)).deleteTask(any(Task.class));
    }

    @Test
    void deleteTask_NotFound() throws Exception {
        // Mock the service call to throw an exception
        when(taskService.findTaskById(taskId)).thenThrow(new RuntimeException());

        // Use the DELETE method
        mockMvc.perform(delete("/api/tasks/delete/{id}", taskId).with(csrf()))
                .andExpect(status().is3xxRedirection()); // Expect redirect to homepage ("/") even on error

        // Verify find was attempted
        verify(taskService, times(1)).findTaskById(taskId);
        // Verify delete was never called
        verify(taskService, times(0)).deleteTask(any(Task.class));
    }
}
