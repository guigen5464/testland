package work.guigen.knowledge.spoon.mock;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TestPerson {
    private Long id;
    private String name;
    private String phone;

    /**
     * test
     *
     * @return hello
     */
    public String hello() {
        return "hello";
    }

}

@Data
class TestInnerClass {
    private String className;

}