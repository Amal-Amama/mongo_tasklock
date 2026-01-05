package com.example.tasklockmicroservice.controller;


import com.example.tasklockmicroservice.model.Task;
import com.example.tasklockmicroservice.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/tasks")
public class TaskController {

    private final TaskRepository repository;

    @PostMapping
    public Task create(@RequestBody String payload) {
        Task task = Task.builder()
                .payload(payload)
                .status("NEW")
                .build();
        return repository.save(task);
    }
}
