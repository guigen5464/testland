package work.guigen.knowledge.basics;

import org.junit.jupiter.api.Test;
import work.guigen.knowledge.basics.mock.BasicPersonInformationPrinter;
import work.guigen.knowledge.basics.mock.BasicsMockPerson;

/**
 * lambda表达式
 * <a href="https://docs.oracle.com/javase/tutorial/java/javaOO/lambdaexpressions.html">...</a>
 * 原文
 * A functional interface is any interface that contains only one abstract method.
 */
public class LambdaTest {
    @Test
    public void test() {
        BasicsMockPerson person = BasicsMockPerson.builder()
                .id(3L)
                .age(31)
                .name("李小二")
                .address("西二桥")
                .build();
        person.print(new BasicPersonInformationPrinter());
        person.print((id, age, name, address) -> "id2:" + id
                + ", age2:" + age
                + ", name2:" + name
                + ", address2:" + address);
    }

}
