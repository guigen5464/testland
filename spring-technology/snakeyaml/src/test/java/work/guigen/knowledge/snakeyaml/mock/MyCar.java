package work.guigen.knowledge.snakeyaml.mock;

import lombok.Data;

import java.util.Date;
import java.util.Map;

@Data
public class MyCar {
    private String plate;
    private Map<MyWheel, Date> wheels;
    private Map<String, Integer> windows;

}