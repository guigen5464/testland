package work.guigen.knowledge.snakeyaml;


import org.junit.jupiter.api.Test;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.nodes.Tag;
import work.guigen.knowledge.snakeyaml.mock.Dice;
import work.guigen.knowledge.snakeyaml.mock.DiceConstructor;
import work.guigen.knowledge.snakeyaml.mock.DiceRepresenter;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class T07_ConstructorsTest {
    @Test
    public void testRepresenter() throws IOException {
        Dice dice = new Dice(3, 6);
//        Representer representer = new Representer(new DumperOptions());
//        representer.addClassTag(Dice.class, Tag.MAP);
//        Yaml yaml = new Yaml(representer);
        Yaml yaml = new Yaml();
        String output = yaml.dump(dice);
        System.out.println(output);
    }

    @Test
    public void testDiceRepresenter() throws IOException {
        Dice dice = new Dice(3, 6);
        Map<String, Dice> data = new HashMap<String, Dice>();
        data.put("gold", dice);
        Yaml yaml = new Yaml(new DiceRepresenter(), new DumperOptions());
        String output = yaml.dump(data);
        System.out.println(output);
    }

    @Test
    public void testConstructor() throws IOException {
        Yaml yaml = new Yaml(new DiceConstructor());
        Object data = yaml.load("{initial hit points: !dice '8d4'}");
        Map<String, Dice> map = (Map<String, Dice>) data;
        System.out.println(data);
        assertEquals(new Dice(8, 4), map.get("initial hit points"));
    }

    @Test
    public void testImplicitResolver() throws IOException {
        Yaml yaml = new Yaml(new DiceConstructor(), new DiceRepresenter(), new DumperOptions());
        yaml.addImplicitResolver(new Tag("!dice"), Pattern.compile("\\d+d\\d+"), "123456789");
        // dump
        Map<String, Dice> treasure = (Map<String, Dice>) new HashMap<String, Dice>();
        treasure.put("treasure", new Dice(10, 20));
        String output = yaml.dump(treasure);
        System.out.println(output);
        assertEquals("{treasure: 10d20}\n", output);
        // load
        Object data = yaml.load("{damage: 5d10}");
        Map<String, Dice> map = (Map<String, Dice>) data;
        assertEquals(new Dice(5, 10), map.get("damage"));
    }
}
