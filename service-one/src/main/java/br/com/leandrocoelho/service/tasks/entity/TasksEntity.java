package br.com.leandrocoelho.service.tasks.entity;

import br.com.leandrocoelho.service.tasks.DTO.TaskRequest;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity(name = "task")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "task")
@Builder
public class TasksEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private LocalDateTime dueDate;
    private boolean notified;
    private String email;


    public TasksEntity (TaskRequest taskRequest){
        this.title = taskRequest.title();
        this.email = taskRequest.email();
        this.dueDate = taskRequest.dueDate();
        this.notified = taskRequest.notified();
    }
}
