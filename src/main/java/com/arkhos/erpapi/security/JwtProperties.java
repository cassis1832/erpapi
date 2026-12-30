package com.arkhos.erpapi.security;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "security.jwt")
public record JwtProperties(String secretBase64, String issuer, long expirationMinutes) {
}
