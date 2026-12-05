package app;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class MainTest {

    @Test
    void banner_isAsciiArtOnSeveralLines() throws Exception {
        String banner = Main.banner("Hi");
        assertTrue(banner.lines().count() > 1, banner);
        assertTrue(banner.contains("|"), banner);
    }

}
