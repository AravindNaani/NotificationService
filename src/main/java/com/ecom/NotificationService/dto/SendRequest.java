package com.ecom.NotificationService.dto;

import com.ecom.NotificationService.constants.Channel;
import lombok.Data;

import java.util.Map;

@Data
public class SendRequest {

    private Channel channel;
    private String recipient;
    private String templateCode;
    private String locale;
    private Map<String, Object> variables;
    private String correlationId;
}
