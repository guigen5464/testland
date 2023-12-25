package work.guigen.knowledge.snakeyaml.mock;

import lombok.Data;

@Data
public class MyWheel implements Comparable<MyWheel> {
    private Integer id;
    private String brand;

    public MyWheel() {
        brand = "Pirelli";
    }

    public int compareTo(MyWheel arg0) {
        return Integer.valueOf(id).compareTo(Integer.valueOf(arg0.id));
    }

}
