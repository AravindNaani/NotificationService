package com.ecom.NotificationService.dto;

import com.ecom.NotificationService.constants.Channel;
import lombok.Data;

@Data
public class TemplateDto {

    private String code;
    private Channel channel;
    private String locale;
    private String subject;
    private String body;
}
