package work.guigen.knowledge.basics.mock;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
public @interface Eats {
    Eat[] value();

}
