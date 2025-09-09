package com.ecom.NotificationService.service.impl;

import com.ecom.NotificationService.service.SmsService;
import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Slf4j
@Service
@ConfigurationProperties(prefix = "twilio")
public class SmsServiceImpl implements SmsService {

    @Value("${twilio.from-number}")
    private String fromNumber;

    @Value("${twilio.account-sid:}")
    private String accountSid;

    @Value("${twilio.auth-token:}")
    private String authToken;

    private boolean initialized = false;

    private void initTwilio() {
        if (!initialized && accountSid != null && !accountSid.isEmpty()) {
            Twilio.init(accountSid, authToken);
            initialized = true;
            log.info("✅ Twilio initialized with account SID: {}", accountSid);
        }
    }

    @Override
    public void sendSms(String to, String body) {
        if (accountSid == null || accountSid.isEmpty()) {
            // fallback: simulate SMS with RestTemplate/log
            log.warn("⚠️ Twilio not configured. Using fallback for SMS.");
            RestTemplate restTemplate = new RestTemplate();
            log.info("📩 SMS to {} -> {}", to, body);
            return;
        }

        try {
            initTwilio();
            Message message = Message.creator(
                    new com.twilio.type.PhoneNumber(to),
                    new com.twilio.type.PhoneNumber(fromNumber),
                    body
            ).create();

            log.info("📩 SMS sent to {} with SID {}", to, message.getSid());
        } catch (Exception e) {
            log.error("❌ Failed to send SMS to {}: {}", to, e.getMessage());
        }
    }
}
