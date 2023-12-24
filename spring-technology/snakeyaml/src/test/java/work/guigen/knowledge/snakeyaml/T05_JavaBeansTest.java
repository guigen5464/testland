package work.guigen.knowledge.snakeyaml;

import org.junit.jupiter.api.Test;
import org.yaml.snakeyaml.Yaml;
import work.guigen.knowledge.snakeyaml.mock.CarWithWheel;
import work.guigen.knowledge.snakeyaml.mock.Wheel;

import java.util.HashMap;
import java.util.Map;

public class T05_JavaBeansTest {
    @Test
    public void testJavaBeans() {
        CarWithWheel car1 = new CarWithWheel();
        car1.setPlate("12-XP-F4");
        Wheel wheel = new Wheel();
        wheel.setId(2);
        car1.setWheel(wheel);
        Map<String, Integer> map = new HashMap<String, Integer>();
        map.put("id", 3);
        car1.setMap(map);
        car1.setPart(new Wheel(4));
        car1.setYear("2008");
        String output = new Yaml().dump(car1);
        System.out.println(output);
    }


}
