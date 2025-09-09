package com.ecom.NotificationService.service;

import com.ecom.NotificationService.entity.Notification;
import com.ecom.NotificationService.entity.Template;

import java.util.Map;

public interface NotificationService {

    Notification createAndSendEmail(Template template, String to, Map<String, Object> vars, String correlationId);

    Notification createAndSendSms(Template template, String to, Map<String, Object> vars, String correlationId);
}
