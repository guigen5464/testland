package work.guigen.knowledge.snakeyaml;

import org.junit.jupiter.api.Test;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.nodes.Tag;
import org.yaml.snakeyaml.representer.Representer;
import work.guigen.knowledge.snakeyaml.mock.Car;
import work.guigen.knowledge.snakeyaml.mock.Util;
import work.guigen.knowledge.snakeyaml.mock.Wheel;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class T06_ShortcutsTest {

    @Test
    public void testDumpClassTag() {
        Car car = new Car();
        car.setPlate("12-XP-F4");
        List<Wheel> wheels = new ArrayList<Wheel>();
        for (int i = 1; i < 6; i++) {
            Wheel wheel = new Wheel();
            wheel.setId(i);
            wheels.add(wheel);
        }
        car.setWheels(wheels);
        Representer representer = new Representer(new DumperOptions());
        representer.addClassTag(Car.class, new Tag("!car"));
        representer.addClassTag(Wheel.class, Tag.MAP);
        Yaml yaml = new Yaml(representer);
//        Yaml yaml = new Yaml(new DumperOptions());
        String output = yaml.dump(car);
        System.out.println(output);
        assertEquals(Util.getLocalResource("snakeyaml/car-without-tags.yaml"), output);
    }
}
