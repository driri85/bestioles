package org.sebsy.bestioles.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.sebsy.bestioles.notif.Notifier;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class  AdoptionServiceTest {

    private final List<String> messages = new ArrayList<>();
    private final List<String> destinataires = new ArrayList<>();
    private AdoptionService service;

    @BeforeEach
    void setUp() {
        Notifier notifier = (to, message) -> {
            destinataires.add(to);
            messages.add(message);
        };
        // 23:30 UTC le 31/12/2026 = 00:30 le 01/01/2027 à Paris
        Clock clock = Clock.fixed(Instant.parse("2026-12-31T23:30:00Z"), ZoneId.of("Europe/Paris"));
        service = new AdoptionService(notifier, clock);
    }

    @Test
    void adopterRetourneLaDateDansLeFuseauDeLHorloge() {
        LocalDate date = service.adopter("Rex", "adrien@example.com");

        assertEquals(LocalDate.of(2027, 1, 1), date);
    }

    @Test
    void adopterNotifieLeDestinataireAvecLaDateFormatee() {
        service.adopter("Rex", "adrien@example.com");

        assertEquals(List.of("adrien@example.com"), destinataires);
        assertEquals(List.of("Adoption de Rex confirmée le 01/01/2027"), messages);
    }
}
