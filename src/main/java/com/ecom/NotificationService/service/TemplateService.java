package com.ecom.NotificationService.service;

import com.ecom.NotificationService.entity.Template;

import java.util.Map;

public interface TemplateService {

    String render(Template template, Map<String, Object> vars);

    String renderSubject(Template template, Map<String, Object> vars);

    Template createTemplate(Template t);

}
