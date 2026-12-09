package org.sebsy.bestioles.security;

import java.time.Instant;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TokenController {

    private final JwtEncoder encoder;

    private final JwtProperties properties;

    public TokenController(JwtEncoder encoder, JwtProperties properties) {
        this.encoder = encoder;
        this.properties = properties;
    }

    @PostMapping("/token")
    public String token(Authentication authentication) {
        Instant maintenant = Instant.now();
        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer(properties.issuer())
                .subject(authentication.getName())
                .issuedAt(maintenant)
                .expiresAt(maintenant.plus(properties.duration()))
                .claim(
                        "roles",
                        authentication.getAuthorities().stream()
                                .map(GrantedAuthority::getAuthority)
                                // Security 7 ajoute FACTOR_PASSWORD, qui n'est pas un rôle
                                .filter(autorite -> autorite.startsWith("ROLE_"))
                                .toList())
                .build();
        return encoder.encode(JwtEncoderParameters.from(claims)).getTokenValue();
    }
}
