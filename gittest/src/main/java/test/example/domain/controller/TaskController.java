package test.example.domain.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import test.example.domain.dto.TaskRequest;
import test.example.domain.dto.TaskResponse;
import test.example.domain.service.TaskService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    public TaskResponse create(@RequestBody TaskRequest request) {
        return taskService.create(request);
    }

    @GetMapping
    public List<TaskResponse> findAll(
            @RequestParam(required = false) Boolean done
    ) {
        return taskService.findAll(done);
    }

    @PatchMapping("/{id}/done")
    public void markDone(@PathVariable Long id) {
        taskService.markDone(id);
    }
}

