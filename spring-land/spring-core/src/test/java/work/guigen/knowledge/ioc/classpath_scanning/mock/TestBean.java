package work.guigen.knowledge.ioc.classpath_scanning.mock;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TestBean {
    private TestBean spouse;
    private String country;
    private Integer age;

    public TestBean(String country) {
        this.country = country;
    }

    public TestBean(String country, Integer age) {
        this.country = country;
        this.age = age;
    }
}
