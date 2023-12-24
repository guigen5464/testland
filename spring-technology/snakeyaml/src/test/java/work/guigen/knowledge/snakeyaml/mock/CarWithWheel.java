package work.guigen.knowledge.snakeyaml.mock;

import lombok.Data;

import java.util.Map;

@Data
public class CarWithWheel {
    private String plate;
    private String year;
    private Wheel wheel;
    private Object part;
    private Map<String, Integer> map;

}