package org.sebsy.bestioles.security;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Duration;

@ConfigurationProperties("bestioles.jwt")
public record JwtProperties(String privateKey, String issuer, Duration duration) {
}
