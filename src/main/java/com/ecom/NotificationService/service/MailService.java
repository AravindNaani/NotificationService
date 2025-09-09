package com.ecom.NotificationService.service;

public interface MailService {

    void sendEmail(String to, String subject, String htmlBody) throws Exception;

}
