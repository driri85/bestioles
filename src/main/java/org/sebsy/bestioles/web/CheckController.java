package org.sebsy.bestioles.web;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.Objects;

@RestController
public class CheckController {

    private static final Logger LOG = LoggerFactory.getLogger(CheckController.class);

    private final boolean down;

    public CheckController(@Value("${HEALTH:}") String health) {
        this.down = "down".equalsIgnoreCase(health);
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        if (down) {
            LOG.warn("health probe answering DOWN (HEALTH=down)");
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(Map.of("status", "DOWN"));
        }
        return ResponseEntity.ok(Map.of("status", "UP"));
    }

    @GetMapping("/version")
    public Map<String, String> version() {
        // la version vient du manifeste du jar : absente quand on lance depuis les classes
        String version = getClass().getPackage().getImplementationVersion();
        return Map.of("version", Objects.requireNonNullElse(version, "dev"));
    }
}
