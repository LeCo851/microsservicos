package br.com.leandrocoelho.service.tasks.service;


import br.com.leandrocoelho.service.tasks.DTO.NotitifcationRequestDto;
import br.com.leandrocoelho.service.tasks.entity.TasksEntity;
import br.com.leandrocoelho.service.tasks.repository.TasksRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@RequiredArgsConstructor
@Component
public class TaskService {
    private final TasksRepository tasksRepository;
    private final NotificationService notificationService;

    public void sendNotificationForDueTasks(){
        LocalDateTime deadLine = LocalDateTime.now().plusDays(1);
        List<TasksEntity> tasksEntities = tasksRepository.findTaskDueWithinDeadline(deadLine);
        for (TasksEntity task: tasksEntities){
            NotitifcationRequestDto notitifcationRequestDto = new NotitifcationRequestDto("Sua tarefa " + task.getTitle() +  " está prestes a vencer",task.getEmail());
            notificationService.sendNotification(notitifcationRequestDto);
            task.setNotified(true);
            tasksRepository.save(task);
        }
    }
}
