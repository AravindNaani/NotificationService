package com.ecom.NotificationService.entity;

import com.ecom.NotificationService.constants.Channel;
import com.ecom.NotificationService.constants.NotificationStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Builder
@Entity
@Table(name = "notifications")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String recipient; // email or phone

    @Column(length = 500)
    private String subject; // for email

    @Column(columnDefinition = "TEXT")
    private String content; // the rendered content

    @Enumerated(EnumType.STRING)
    private Channel channel;

    @Enumerated(EnumType.STRING)
    private NotificationStatus status;

    private String templateCode; // optional

    private Instant createdAt;
    private Instant sentAt;

    private String correlationId; // optional tracing

}
