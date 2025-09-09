package com.ecom.NotificationService.entity;

import com.ecom.NotificationService.constants.Channel;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "user_preferences")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserPreference {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private boolean marketingOptIn;
    @Enumerated(EnumType.STRING)
    private Channel preferredChannel; // EMAIL or SMS

}
