package com.todo.rails.elite.starter.code.service;

import com.todo.rails.elite.starter.code.model.Task;
import com.todo.rails.elite.starter.code.repository.TaskRepository;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

// reformat code. Use your IDE's formatting tools to ensure consistent indentation and spacing.
// add method comments. Add method-level comments to explain the purpose and logic of methods.
// Log Exceptions. Use SLF4J to log exceptions in the service and controller layers.

@Service
public class TaskService {
    private final TaskRepository taskRepository;

    // Add SLF4J logger here
    // Example: private static final Logger logger = LoggerFactory.getLogger(TaskService.class);
    private static final Logger logger = LoggerFactory.getLogger(TaskService.class);

    @Autowired
    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    /**
     * Checks if newTask exists and if not, it adds to the newTask repository
     * @param newTask - non-null newTask passed in to be added to newTask repository
     * @return
     * @throws RuntimeException
     */
    public Task createTask(@NotNull(message = "Task cannot be null") Task newTask) throws RuntimeException {
        logger.info("Attempting to add a new task with title: {}", newTask.getTitle());
        
        Optional<Task> existingTask = taskRepository.findByTitle(newTask.getTitle());
        
        if (existingTask.isPresent()) {
            logger.warn("Task creation failed: A task with title '{}' alread exists.", newTask.getTitle());
            throw new RuntimeException("Task already exists");
        }
        return taskRepository.save(newTask);
    }

    /**
     * Method to lookup and retrieve Task by the ID (Unique Identifier)
     * @param taskId - Unique identifier value for task to look up
     * @return
     * @throws RuntimeException
     */
    public Task findTaskById(@NotNull(message = "Id cannot be null") Long taskId) throws RuntimeException {
        logger.debug("Searching for task with ID: {}", taskId);
        return taskRepository.findById(taskId)
                .orElseThrow(
                        () -> {
                            logger.error("Task with ID {} not found.", taskId);
                            return new RuntimeException("Task not found");
                        }
                );
    }

    /**
     * Function to look up and retrieve Task by taskTitle
     * @param taskTitle - taskTitle of given task to look up in repository
     * @return
     * @throws RuntimeException
     */
    public Task findTaskByTitle(
            @NotNull(message = "Title cannot be null")
            @NotBlank(message = "Title cannot be blank")
            String taskTitle
    ) throws RuntimeException {
        logger.debug("Searching for task with taskTitle: {}", taskTitle);
        return taskRepository.findByTitle(taskTitle)
                .orElseThrow(
                        () -> {
                            logger.error("Task with title '{}' not found.", taskTitle);
                            return new RuntimeException("Task not found");
                        }
                );
    }

    /**
     *  Function to retrieve list of all tasks in task repository
     * @return - returns a List of all the tasks currently stored in the repository
     */
    public List<Task> retrieveAllTasks() {
        List<Task> allTasks = taskRepository.findAll();

        if (allTasks.isEmpty()) {
            logger.debug("No tasks found in the repository.");
            return List.of();
        }
        logger.debug("Retrieved {} tasks from the repository.", allTasks.size());
        return allTasks;
    }

    /**
     * Function to make updates to existing tasks stored in the updatedTaskData repository
     * @param updatedTaskData - updatedTaskData to look up and make updates to
     * @return - returns the updated updatedTaskData
     * @throws RuntimeException
     */
    public Task updateTask(@NotNull(message = "Task cannot be null") Task updatedTaskData) throws RuntimeException {
        logger.info("Attempting to update updatedTaskData with title: {}", updatedTaskData.getTitle());

        // use meaningful names. Rename variables and methods for clarity. Ex - existingTaskOptional can be refactored to existingTask.
        Optional<Task> existingTaskOptional = taskRepository.findByTitle(updatedTaskData.getTitle());
        if (existingTaskOptional.isEmpty()) {
            logger.error("Update failed: Task with title '{}' not found.", updatedTaskData.getTitle());
            throw new RuntimeException("Task not found");
        }
        Task existingTask = existingTaskOptional.get();
        existingTask.setTitle(updatedTaskData.getTitle());
        existingTask.setDescription(updatedTaskData.getDescription());
        existingTask.setCompleted(updatedTaskData.isCompleted());
        existingTask.setDueDate(updatedTaskData.getDueDate());

        logger.info("Successfully updated task: {}", existingTask.getTitle());
        return taskRepository.save(existingTask);
    }

    /**
     * Function to delete a taskToDelete from the taskToDelete repository
     * @param taskToDelete - taskToDelete to look up and delete
     * @throws RuntimeException
     */
    public void deleteTask(@NotNull(message = "Task cannot be null") Task taskToDelete) throws RuntimeException {
        logger.warn("Attempting to delete task with title: {}", taskToDelete.getTitle());

        Optional<Task> existingTaskOptional = taskRepository.findByTitle(taskToDelete.getTitle());

        if (existingTaskOptional.isEmpty()) {
            logger.error("Deletion failed: Task with title '{}' not found.", taskToDelete.getTitle());
            throw new RuntimeException("Task not found");
        }

        Task existingTask = existingTaskOptional.get();
        taskRepository.delete(existingTask);
        logger.warn("Successfully deleted task: {}", existingTask.getTitle());
    }

    /**
     * Function to retrieve all tasks that have not been completed
     * @return
     */
    public List<Task> retrievePendingTasks() {
        List<Task> allTasks = retrieveAllTasks();
        if (allTasks.isEmpty()) {
            return List.of();
        }
        List<Task> pendingTasks = allTasks.stream()
                .filter(task -> !task.isCompleted())
                .toList();

        logger.debug("Retrieved {} pending tasks.", pendingTasks.size());
        return pendingTasks;
    }

    /**
     * Function to retrieve all tasks that have been completed
     * @return
     */
    public List<Task> retrieveCompletedTasks() {
        List<Task> allTasks = retrieveAllTasks();

        if (allTasks.isEmpty()) {
            return List.of();
        }

        List<Task> completedTasks =  allTasks.stream()
                .filter(Task::isCompleted)
                .toList();

        logger.debug("Retrieved {} completed tasks.", completedTasks.size());
        return completedTasks;
    }

    /**
     * Function that returns a list of all tasks that are due today
     * @return
     */
    public List<Task> retrieveTasksDueToday() {
        List<Task> allTasks = retrieveAllTasks();

        if (allTasks.isEmpty()) {
            return List.of();
        }

        List<Task> tasksDueToday =  allTasks.stream()
                .filter(
                        task -> !task.isCompleted()
                )
                .filter(
                        task -> task.getDueDate()
                                .isEqual(LocalDate.now())
                )
                .toList();

        logger.debug("Retreived {} tasks that are due today.", tasksDueToday.size());
        return tasksDueToday;
    }
}
