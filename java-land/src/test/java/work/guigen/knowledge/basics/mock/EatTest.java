package work.guigen.knowledge.basics.mock;

import lombok.Data;

@Eat(eatWhat = "水果", eatWhen = "下午", eatWhere = "水果店")
@Eat(eatWhat = "饭", eatWhen = "中午", eatWhere = "家里")
@Data
public class EatTest {
    private Long id;
    private String name;

}
