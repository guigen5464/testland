package work.guigen.knowledge.unofficial_jvm.mock;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class People {
    private Long id;
    private String name;
    private String phone;
    private Address address;
    private Fruit fruitLiked;

}
