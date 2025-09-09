package com.ecom.NotificationService.service.impl;

import com.ecom.NotificationService.entity.Template;
import com.ecom.NotificationService.repository.TemplateRepository;
import com.ecom.NotificationService.service.TemplateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Map;

@Service
public class TemplatServiceImpl implements TemplateService {

    @Autowired
    private TemplateRepository templateRepository;

    @Override
    public String render(Template template, Map<String, Object> vars) {
        // minimal renderer: replace {{key}} with value.toString()
        String body = template.getBody();
        if (vars == null || body == null ) return body;
        for (Map.Entry<String, Object> e : vars.entrySet()) {
            System.out.println("Replacing {{" + e.getKey() + "}} with " + e.getValue());
            body = body.replace("{{" + e.getKey() + "}}", e.getValue() == null ? "" : e.getValue().toString());
        }
        return body;
    }

    public String renderSubject(Template template, Map<String, Object> vars) {
        String subject = template.getSubject();
        if (vars == null || subject == null) return subject;
        for (Map.Entry<String, Object> e : vars.entrySet()) {
            subject = subject.replace("{{" + e.getKey() + "}}", e.getValue() == null ? "" : e.getValue().toString());
        }
        return subject;
    }

    @Override
    public Template createTemplate(Template t) {
        t.setCreatedAt(Instant.now());
        t.setUpdatedAt(Instant.now());
        return templateRepository.save(t);
    }
}
