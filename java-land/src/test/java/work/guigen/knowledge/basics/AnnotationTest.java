package work.guigen.knowledge.basics;

import org.junit.jupiter.api.Test;
import work.guigen.knowledge.basics.mock.Eat;
import work.guigen.knowledge.basics.mock.EatTest;
import work.guigen.knowledge.basics.mock.Eats;

public class AnnotationTest {
    @Test
    public void test() {
        Eats eats = EatTest.class.getAnnotation(Eats.class);
        for (Eat eat : eats.value()) {
            System.out.println("吃了什么？" + eat.eatWhat());
            System.out.println("什么时候吃的？" + eat.eatWhen());
            System.out.println("在哪里吃的？" + eat.eatWhere());
        }
        System.out.println();

        Eat[] eats2 = EatTest.class.getAnnotationsByType(Eat.class);
        for (Eat eat : eats2) {
            System.out.println("吃了什么？" + eat.eatWhat());
            System.out.println("什么时候吃的？" + eat.eatWhen());
            System.out.println("在哪里吃的？" + eat.eatWhere());
        }
    }

}
