package org.sebsy.bestioles;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@Tag("integration") // a besoin de MariaDB (Docker)
@SpringBootTest
class BestiolesApplicationTests {

    @Test
    void contextLoads() {}
}
