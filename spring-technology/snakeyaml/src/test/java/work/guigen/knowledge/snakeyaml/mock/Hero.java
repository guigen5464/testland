package work.guigen.knowledge.snakeyaml.mock;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Hero {
    private String name;
    private Integer hp;
    private Integer sp;

}
