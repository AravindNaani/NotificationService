package com.ecom.NotificationService.controller;

import com.ecom.NotificationService.dto.SendRequest;
import com.ecom.NotificationService.dto.TemplateDto;
import com.ecom.NotificationService.entity.Template;
import com.ecom.NotificationService.repository.TemplateRepository;
import com.ecom.NotificationService.service.NotificationService;
import com.ecom.NotificationService.service.TemplateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/notification")
public class NotificationController {

    @Autowired
    private NotificationService notificationService;

    @Autowired
    private TemplateService templateService;

    @Autowired
    private TemplateRepository templateRepository;

    @PostMapping("/send")
    public ResponseEntity<?> send(@RequestBody SendRequest request) {
        Optional<Template> tpl = templateRepository.findByCodeAndLocale(request.getTemplateCode(), request.getLocale() == null ? "en" : request.getLocale());
        if (tpl.isEmpty()) {
            return ResponseEntity.badRequest().body("Template not found");
        }
        var t = tpl.get();
        if (request.getChannel() == null) return ResponseEntity.badRequest().body("channel required");
        if (request.getChannel().name().equals("EMAIL")) {
            var res = notificationService.createAndSendEmail(t, request.getRecipient(), request.getVariables(), request.getCorrelationId());
            return ResponseEntity.ok(res);
        } else {
            var res = notificationService.createAndSendSms(t, request.getRecipient(), request.getVariables(), request.getCorrelationId());
            return ResponseEntity.ok(res);
        }
    }

    @PostMapping("/templates")
    public ResponseEntity<?> createTemplate(@RequestBody TemplateDto dto) {
        Template t = Template.builder()
                .code(dto.getCode())
                .channel(dto.getChannel())
                .locale(dto.getLocale() == null ? "en" : dto.getLocale())
                .subject(dto.getSubject())
                .body(dto.getBody())
                .createdAt(java.time.Instant.now())
                .updatedAt(java.time.Instant.now())
                .build();
        return ResponseEntity.ok(templateService.createTemplate(t));
    }

}
