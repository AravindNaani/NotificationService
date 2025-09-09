package com.ecom.NotificationService.entity;

import com.ecom.NotificationService.constants.Channel;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "templates",
    uniqueConstraints =
         @UniqueConstraint(columnNames = {"code", "channel"}))
public class Template {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String code; // e.g., OTP_SMS, FORGOT_PASSWORD_EMAIL

    @Enumerated(EnumType.STRING)
    private Channel channel;

    private String subject; // email subject

    @Column(columnDefinition = "TEXT")
    private String body; // template body with placeholders like {{name}}, {{otp}}

    private String locale; // en, hi, etc.

    private Instant createdAt;
    private Instant updatedAt;
}
