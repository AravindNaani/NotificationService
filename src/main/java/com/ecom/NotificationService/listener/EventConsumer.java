package com.ecom.NotificationService.listener;

import com.ecom.NotificationService.entity.Template;
import com.ecom.NotificationService.repository.TemplateRepository;
import com.ecom.NotificationService.service.NotificationService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Component
public class EventConsumer {

    private ObjectMapper objectMapper = new ObjectMapper();

    @Autowired
    private TemplateRepository templateRepository;

    @Autowired
    private NotificationService notificationService;

    @KafkaListener(topics = {"user.registered", "auth.otp.requested", "auth.password.reset.requested"}, groupId = "${spring.kafka.group-id}")
    public void consume(String message,
                            @Header(KafkaHeaders.RECEIVED_TOPIC) String topic) {
        try {
            JsonNode root = objectMapper.readTree(message);
            String event = root.path("eventType").asText(); // optional pattern
            switch (topic) {
                case "user.registered" -> handleUserRegistered(root);
                case "auth.otp.requested" -> handleOtpRequested(root);
                case "auth.password.reset.requested" -> handlePasswordReset(root);
                default -> System.out.println("Unhandled event type: " + topic);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void handleUserRegistered(JsonNode node) {
        String email = node.path("email").asText();
        String username = node.path("username").asText("");
        Optional<Template> tpl = templateRepository.findByCodeAndLocale("USER_REGISTER_EMAIL", "en");
        tpl.ifPresent(template -> {
            Map<String, Object> vars = new HashMap<>();
            vars.put("userName", username);
            vars.put("email", email);
            notificationService.createAndSendEmail(template, email, vars, node.path("eventId").asText(null));
        });
    }

    private void handleOtpRequested(JsonNode node) {
        String phone = node.path("phoneNumber").asText();
        String otp = node.path("otp").asText();
        Optional<Template> tpl = templateRepository.findByCodeAndLocale("OTP_SMS", "en");
        tpl.ifPresent(template -> {
            Map<String, Object> vars = new HashMap<>();
            vars.put("otp", otp);
            notificationService.createAndSendSms(template, phone, vars, node.path("eventId").asText(null));
        });
    }

    private void handlePasswordReset(JsonNode node) {
        String email = node.path("email").asText();
        String link = node.path("resetUrl").asText();
        String username = node.path("userName").asText("");
        System.out.println("Password reset link: " + link + " for user: " + username);
        Optional<Template> tpl = templateRepository.findByCodeAndLocale("PASSWORD_RESET_EMAIL", "en");
        tpl.ifPresent(template -> {
            Map<String, Object> vars = new HashMap<>();
            vars.put("resetUrl", link);
            vars.put("userName", username);
            notificationService.createAndSendEmail(template, email, vars, node.path("eventId").asText(null));
        });
    }
}
