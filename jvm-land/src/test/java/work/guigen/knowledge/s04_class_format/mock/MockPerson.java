package work.guigen.knowledge.s04_class_format.mock;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MockPerson {
    private Long id;
    private String name;
    private Integer age;

}
