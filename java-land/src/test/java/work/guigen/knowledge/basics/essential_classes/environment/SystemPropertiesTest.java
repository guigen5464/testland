package work.guigen.knowledge.basics.essential_classes.environment;

import org.junit.jupiter.api.Test;

import java.util.List;

public class SystemPropertiesTest {
    @Test
    public void test() {
        System.out.println(System.getenv());
        List<String> keys = List.of(
                "file.separator",
                "java.class.path",
                "java.home",
                "java.vendor",
                "java.vendor.url",
                "java.version",
                "line.separator",
                "os.arch",
                "os.name",
                "os.version",
                "path.separator",
                "user.dir",
                "user.home",
                "user.name"
        );
        for (String key : keys) {
            System.out.println(System.getProperty(key));
        }
    }

}
