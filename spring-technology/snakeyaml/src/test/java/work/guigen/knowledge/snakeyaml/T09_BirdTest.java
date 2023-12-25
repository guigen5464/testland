package work.guigen.knowledge.snakeyaml;

import org.junit.jupiter.api.Test;
import org.yaml.snakeyaml.Yaml;
import work.guigen.knowledge.snakeyaml.mock.Bird;
import work.guigen.knowledge.snakeyaml.mock.Nest;

import java.beans.IntrospectionException;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class T09_BirdTest {

    @Test
    public void testHome() throws IntrospectionException {
        Bird bird = new Bird();
        bird.setName("Eagle");
        Nest home = new Nest();
        home = new Nest();
        home.setHeight(3);
        bird.setHome(home);
        Yaml yaml = new Yaml();
        String output = yaml.dumpAsMap(bird);
        Bird parsed;
        String javaVendor = System.getProperty("java.vm.name");
        Yaml loader = new Yaml();
        // no global tags
        System.out.println("java.vm.name: " + javaVendor);
        // 这段话是原来的报错信息。"no global tags must be emitted.",
        assertEquals("home:\n  height: 3\nname: Eagle\n", output);
        parsed = loader.loadAs(output, Bird.class);
        assertEquals(bird.getName(), parsed.getName());
        assertEquals(bird.getHome().getHeight(), parsed.getHome().getHeight());
    }
}