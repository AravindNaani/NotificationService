package com.ecom.NotificationService.service.impl;

import com.ecom.NotificationService.service.MailService;
import jakarta.annotation.PostConstruct;
import jakarta.mail.internet.MimeMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class MailServiceImpl implements MailService {

    @Autowired
    private JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String from;

    @Value("${spring.mail.password:NOT_FOUND}")
    private String mailPassword;

    @PostConstruct
    public void checkMailPassword() {
        System.out.println(">>> Loaded mail password = " + mailPassword);
    }

    @Override
    public void sendEmail(String to, String subject, String htmlBody) throws Exception {

        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
        helper.setFrom(from);
        helper.setTo(to);
        helper.setSubject(subject == null ? "" : subject);
        helper.setText(htmlBody == null ? "" : htmlBody, true);
        log.info(">>> Sending email to: {}", to);
        mailSender.send(message);

    }
}
