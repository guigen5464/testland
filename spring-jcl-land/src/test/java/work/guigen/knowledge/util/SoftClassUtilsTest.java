package work.guigen.knowledge.util;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SoftClassUtilsTest {
    @Test
    public void test() {
        Assertions.assertTrue(SoftClassUtils.isPresent("work.guigen.knowledge.util.mock.ClassUtilsMockClass"));
        Assertions.assertFalse(SoftClassUtils.isPresent("work.guigen.knowledge.util.Test"));
        Assertions.assertTrue(SoftClassUtils.isPresent("org.junit.jupiter.api.AfterAll"));
    }

}
