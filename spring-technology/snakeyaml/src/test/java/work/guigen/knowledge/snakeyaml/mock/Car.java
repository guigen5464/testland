package work.guigen.knowledge.snakeyaml.mock;

import lombok.Data;

import java.util.List;

@Data
public class Car {
    private String plate;
    private List<Wheel> wheels;

}