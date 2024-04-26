package work.guigen.knowledge.spoon;

import org.junit.jupiter.api.Test;
import spoon.Launcher;
import spoon.SpoonAPI;
import spoon.reflect.code.CtConstructorCall;
import spoon.reflect.declaration.CtClass;
import spoon.reflect.visitor.filter.AbstractFilter;

import java.util.TreeSet;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class StartTest {
    /**
     * start
     */
    @Test
    public void test() {
        CtClass l = Launcher.parseClass("class A { void m() { System.out.println(\"yeah\");} }");
        System.out.println(l);
    }

}
