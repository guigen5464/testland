package work.guigen.knowledge.spel.language_reference;

import org.junit.jupiter.api.Test;
import org.springframework.expression.ExpressionParser;
import org.springframework.expression.IndexAccessor;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.expression.spel.support.ReflectiveIndexAccessor;
import org.springframework.expression.spel.support.StandardEvaluationContext;
import work.guigen.knowledge.spel.mock.Color;
import work.guigen.knowledge.spel.mock.FruitMap;
import work.guigen.knowledge.spel.mock.Inventor;

import java.util.HashMap;
import java.util.Map;

/**
 * <a href="https://docs.spring.io/spring-framework/reference/core/expressions/language-ref/properties-arrays.html">...</a>
 */
public class T02PropertiesEtcTest {
    // Create an inventor to use as the root context object.


    @Test
    public void test() {
        ExpressionParser parser = new SpelExpressionParser();
        StandardEvaluationContext context = new StandardEvaluationContext();

        // evaluates to 1856
//        int year = (Integer) parser.parseExpression("birthdate.year + 1900").getValue(context);
//        System.out.println(year);
//
//        // evaluates to "Smiljan"
//        String city = (String) parser.parseExpression("placeOfBirth.city").getValue(context);
//        System.out.println(city);
    }

    @Test
    public void test2() {
        ExpressionParser parser = new SpelExpressionParser();
        StandardEvaluationContext context = new StandardEvaluationContext();

        // Inventions Array

//        // evaluates to "Induction motor"
//        String invention = parser.parseExpression("inventions[3]").getValue(
//                context, tesla, String.class);
//        System.out.println(invention);

        // Members List

//        // evaluates to "Nikola Tesla"
//        String name = parser.parseExpression("members[0].name").getValue(
//                context, ieee, String.class);
//
//        // List and Array Indexing
//
//        // evaluates to "Wireless communication"
//        String invention = parser.parseExpression("members[0].inventions[6]").getValue(
//                context, ieee, String.class);
    }

    @Test
    public void test3() {
        ExpressionParser parser = new SpelExpressionParser();
        StandardEvaluationContext context = new StandardEvaluationContext();

        Inventor tesla = new Inventor("Nikola Tesla", null);

        // evaluates to "Nikola Tesla"
        String name = parser.parseExpression("#root['name']")
                .getValue(context, tesla, String.class);
        System.out.println(name);
    }

    /**
     * Indexing into Custom Structures
     */
    @Test
    public void test4() {
        ExpressionParser parser = new SpelExpressionParser();
        StandardEvaluationContext context = new StandardEvaluationContext();

        // Create a ReflectiveIndexAccessor for FruitMap
        IndexAccessor fruitMapAccessor = new ReflectiveIndexAccessor(
                FruitMap.class, Color.class, "getFruit", "setFruit");

        // Register the IndexAccessor for FruitMap
        context.addIndexAccessor(fruitMapAccessor);

        // Register the fruitMap variable
        context.setVariable("fruitMap", new FruitMap());

        // evaluates to "cherry"
        String fruit = parser.parseExpression("#fruitMap[T(work.guigen.knowledge.spel.mock.Color).RED]")
                .getValue(context, String.class);

        System.out.println(fruit);
    }

}
