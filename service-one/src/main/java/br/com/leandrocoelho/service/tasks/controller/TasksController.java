package br.com.leandrocoelho.service.tasks.controller;

import br.com.leandrocoelho.service.tasks.DTO.TaskRequest;
import br.com.leandrocoelho.service.tasks.entity.TasksEntity;
import br.com.leandrocoelho.service.tasks.repository.TasksRepository;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TasksController {

    private final TasksRepository tasksRepository;

    @PostMapping
    public ResponseEntity<TasksEntity> createTask(@RequestBody TaskRequest taskRequest){
        TasksEntity tasksEntity = new TasksEntity(taskRequest);
        return ResponseEntity.ok(this.tasksRepository.save(tasksEntity));
    }
}

