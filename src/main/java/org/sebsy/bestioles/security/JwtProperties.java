package org.sebsy.bestioles.security;

import java.time.Duration;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("bestioles.jwt")
public record JwtProperties(String privateKey, String issuer, Duration duration) {}
