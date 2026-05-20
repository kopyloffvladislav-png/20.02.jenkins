package tests.simple;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class DisabledTests {
    @Disabled("Просто так")
    @Test
    void test1() {
        assertTrue(false);
    }

    @Disabled
    @Test
    void test2() {
        assertTrue(false);
    }

}