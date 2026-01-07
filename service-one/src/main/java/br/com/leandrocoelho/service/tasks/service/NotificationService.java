package br.com.leandrocoelho.service.tasks.service;

import br.com.leandrocoelho.service.tasks.DTO.NotitifcationRequestDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name = "service-notification")
public interface NotificationService {
    @PostMapping("/notification")
    void sendNotification(NotitifcationRequestDto notitifcationRequestDto);
}
