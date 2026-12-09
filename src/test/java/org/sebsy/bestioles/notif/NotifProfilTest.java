package org.sebsy.bestioles.notif;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

import java.util.List;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.sebsy.bestioles.service.AlerteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.util.ReflectionTestUtils;

@Tag("integration") // a besoin de MariaDB (Docker)
class NotifProfilTest {

    @Nested
    @SpringBootTest
    @ActiveProfiles("dev")
    class EnDev {
        @Autowired
        Notifier notifier;

        @Autowired
        AlerteService alerte;

        @Autowired
        List<Notifier> tous;

        @Test
        void aucunEmail() {
            assertInstanceOf(ConsoleNotifier.class, notifier);
            assertEquals(false, tous.stream().anyMatch(n -> n instanceof EmailNotifier));
            List<?> l = (List<?>) ReflectionTestUtils.getField(alerte, "notifiers");
            assertEquals(false, l.stream().anyMatch(n -> n instanceof EmailNotifier));
        }
    }

    @Nested
    @SpringBootTest
    class HorsDev {
        @Autowired
        Notifier notifier;

        @Autowired
        List<Notifier> tous;

        @Test
        void inchange() {
            assertInstanceOf(EmailNotifier.class, notifier);
            assertEquals(false, tous.stream().anyMatch(n -> n instanceof ConsoleNotifier));
        }
    }
}
