package work.guigen.knowledge.snakeyaml;

import org.junit.jupiter.api.Test;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.Yaml;
import work.guigen.knowledge.snakeyaml.mock.EnumBean;
import work.guigen.knowledge.snakeyaml.mock.Suit;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class T08_EnumTest {
    @Test
    public void testDumpEnum() {
        Yaml yaml = new Yaml();
        String output = yaml.dump(Suit.CLUBS);
        System.out.println(output);
        assertEquals("!!work.guigen.knowledge.snakeyaml.mock.Suit 'CLUBS'\n", output);
    }

    @Test
    public void testLoadEnum() {
//        Yaml yaml = new Yaml();
        Yaml yaml = YamlCreator.allowClassPrefix("work");
        Suit suit = (Suit) yaml.load("!!work.guigen.knowledge.snakeyaml.mock.Suit 'CLUBS'");
        assertEquals(Suit.CLUBS, suit);
    }

    @Test
    public void testDumpEnumBean() {
        DumperOptions options = new DumperOptions();
        options.setDefaultFlowStyle(DumperOptions.FlowStyle.BLOCK);
        Yaml yaml = new Yaml(options);
        EnumBean bean = new EnumBean();
        bean.setId(17);
        bean.setSuit(Suit.SPADES);
        String output = yaml.dump(bean);
        System.out.println(output);
    }

}
