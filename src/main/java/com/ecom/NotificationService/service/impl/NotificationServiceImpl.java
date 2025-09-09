package com.ecom.NotificationService.service.impl;

import com.ecom.NotificationService.constants.Channel;
import com.ecom.NotificationService.constants.NotificationStatus;
import com.ecom.NotificationService.entity.Notification;
import com.ecom.NotificationService.entity.Template;
import com.ecom.NotificationService.repository.NotificationRepository;
import com.ecom.NotificationService.service.MailService;
import com.ecom.NotificationService.service.NotificationService;
import com.ecom.NotificationService.service.SmsService;
import com.ecom.NotificationService.service.TemplateService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Map;

@Service
@Slf4j
public class NotificationServiceImpl implements NotificationService {

    @Autowired
    private NotificationRepository notificationRepository;

    @Autowired
    private TemplateService templateService;

    @Autowired
    private MailService mailService;

    @Autowired
    private SmsService smsService;

    @Override
    public Notification createAndSendEmail(Template template, String to, Map<String, Object> vars, String correlationId) {
        String html = templateService.render(template, vars);
        String renderedSubject = templateService.renderSubject(template, vars);
        Notification n = Notification.builder()
                .recipient(to)
                .subject(renderedSubject)
                .content(html)
                .channel(Channel.EMAIL)
                .status(NotificationStatus.PENDING)
                .templateCode(template.getCode())
                .createdAt(Instant.now())
                .correlationId(correlationId)
                .build();
        n = notificationRepository.save(n);

        try {
            mailService.sendEmail(to, renderedSubject, html);
            n.setStatus(NotificationStatus.SENT);
            n.setSentAt(Instant.now());
        } catch (Exception ex) {
            n.setStatus(NotificationStatus.FAILED);
        }
        return notificationRepository.save(n);
    }

    @Override
    public Notification createAndSendSms(Template template, String to, Map<String, Object> vars, String correlationId) {
        String text = templateService.render(template, vars);
        Notification n = Notification.builder()
                .recipient(to)
                .content(text)
                .channel(Channel.SMS)
                .status(NotificationStatus.PENDING)
                .templateCode(template.getCode())
                .createdAt(Instant.now())
                .correlationId(correlationId)
                .build();
        n = notificationRepository.save(n);

        try {
            smsService.sendSms(to, text);
            n.setStatus(NotificationStatus.SENT);
            n.setSentAt(Instant.now());
        } catch (Exception ex) {
            n.setStatus(NotificationStatus.FAILED);
        }
        return notificationRepository.save(n);
    }
}
