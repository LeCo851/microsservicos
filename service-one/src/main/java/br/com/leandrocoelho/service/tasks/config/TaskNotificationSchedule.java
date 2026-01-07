package br.com.leandrocoelho.service.tasks.config;



import br.com.leandrocoelho.service.tasks.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TaskNotificationSchedule {
    private final TaskService taskService;

    @Scheduled(fixedRate = 60)
    public void checkAndNotifyTasks(){
        this.taskService.sendNotificationForDueTasks();

    }
}
