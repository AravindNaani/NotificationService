package com.ecom.NotificationService.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "provider_accounts")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProviderAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String providerName;
    private String apiKey; // store securely in prod (encrypted)
    private String username;
    private String fromAddress;
    private boolean active;

}
