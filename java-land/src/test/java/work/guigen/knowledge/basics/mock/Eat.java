package work.guigen.knowledge.basics.mock;

import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
@Repeatable(Eats.class)
public @interface Eat {
    String eatWhat();

    String eatWhen();

    String eatWhere();

}
