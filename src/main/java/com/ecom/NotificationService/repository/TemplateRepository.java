package com.ecom.NotificationService.repository;

import com.ecom.NotificationService.entity.Template;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TemplateRepository extends JpaRepository<Template, Long> {

    Optional<Template> findByCodeAndLocale(String code, String locale);
}
