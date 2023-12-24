package work.guigen.knowledge.snakeyaml.mock;

import lombok.Data;

@Data
public class Dice {
    private Integer a;
    private Integer b;

    public Dice(Integer a, Integer b) {
        super();
        this.a = a;
        this.b = b;
    }

}