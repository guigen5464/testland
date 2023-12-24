package work.guigen.knowledge.snakeyaml;

import org.junit.jupiter.api.Test;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.Yaml;
import work.guigen.knowledge.snakeyaml.mock.Hero;

import java.io.StringWriter;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 *
 */
public class T04_DumpingYamlTest {
    @Test
    public void testDump() {
        Map<String, Object> data = new HashMap<String, Object>();
        data.put("name", "Silenthand Olleander");
        data.put("race", "Human");
        data.put("traits", new String[]{"ONE_HAND", "ONE_EYE"});
        Yaml yaml = new Yaml();
        String output = yaml.dump(data);
        System.out.println(output);
    }

    @Test
    public void testDumpWriter() {
        Map<String, Object> data = new HashMap<String, Object>();
        data.put("name", "Silenthand Olleander");
        data.put("race", "Human");
        data.put("traits", new String[]{"ONE_HAND", "ONE_EYE"});
        Yaml yaml = new Yaml();
        StringWriter writer = new StringWriter();
        yaml.dump(data, writer);
        System.out.println(writer.toString());
    }

    @Test
    public void testDumpMany() {
        List<Integer> docs = new LinkedList<Integer>();
        for (int i = 1; i < 4; i++) {
            docs.add(i);
        }
        DumperOptions options = new DumperOptions();
        options.setExplicitStart(true);
        Yaml yaml = new Yaml(options);
        System.out.println(yaml.dump(docs));
        System.out.println(yaml.dumpAll(docs.iterator()));
    }

    @Test
    public void testDumpCustomJavaClass() {
        Hero hero = new Hero("Galain Ysseleg", -3, 2);
        Yaml yaml = new Yaml();
        String output = yaml.dump(hero);
        System.out.println(output);
        assertEquals("!!work.guigen.knowledge.snakeyaml.mock.Hero {hp: -3, name: Galain Ysseleg, sp: 2}\n", output);
    }

    @Test
    public void testDumperOptions() {
        List<Integer> data = new LinkedList<Integer>();
        for (int i = 0; i < 50; i++) {
            data.add(i);
        }
        Yaml yaml = new Yaml();
        String output = yaml.dump(data);
        System.out.println(output);
        //
        DumperOptions options = new DumperOptions();
        options.setWidth(50);
        options.setIndent(4);
        yaml = new Yaml(options);
        output = yaml.dump(data);
        System.out.println(output);
    }

    @Test
    public void testDumperOptionsCanonical() {
        List<Integer> data = new LinkedList<Integer>();
        for (int i = 0; i < 5; i++) {
            data.add(i);
        }
        DumperOptions options = new DumperOptions();
        options.setCanonical(true);
        Yaml yaml = new Yaml(options);
        String output = yaml.dump(data);
        System.out.println(output);
    }

    @Test
    public void testDumperOptionsFlowStyle() {
        List<Integer> data = new LinkedList<Integer>();
        for (int i = 0; i < 5; i++) {
            data.add(i);
        }
        DumperOptions options = new DumperOptions();
        options.setDefaultFlowStyle(DumperOptions.FlowStyle.BLOCK);
        Yaml yaml = new Yaml(options);
        String output = yaml.dump(data);
        System.out.println(output);
    }

    @Test
    public void testDumperOptionsStyle() {
        List<Integer> data = new LinkedList<Integer>();
        for (int i = 0; i < 5; i++) {
            data.add(i);
        }
        DumperOptions options = new DumperOptions();
        options.setDefaultScalarStyle(DumperOptions.ScalarStyle.DOUBLE_QUOTED);
        Yaml yaml = new Yaml(options);
        String output = yaml.dump(data);
        System.out.println(output);
    }


}
