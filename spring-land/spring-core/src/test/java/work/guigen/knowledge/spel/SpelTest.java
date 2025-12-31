package work.guigen.knowledge.spel;

import org.junit.jupiter.api.Test;
import org.springframework.expression.Expression;
import org.springframework.expression.spel.SpelParserConfiguration;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.expression.spel.support.StandardEvaluationContext;
import work.guigen.knowledge.spel.mock.Person;

public class SpelTest {
    public static void main(String[] args) {
        new SpelTest().parseObject();
    }

    public void parseObject() {
        SpelExpressionParser parser = new SpelExpressionParser();
        StandardEvaluationContext context = new StandardEvaluationContext();
        context.setVariable("e", Person.builder().id(3L).name("John").address("dizhi").build());
        Object name = parser.parseExpression("#e").getValue(context);
        System.out.println(name);
        Object name2 = parser.parseExpression("#e.name").getValue(context);
        System.out.println(name2);
    }


    @Test
    public void testParse() {
        SpelExpressionParser parser = new SpelExpressionParser();
        Expression exp = parser.parseExpression("new String('hello world').toUpperCase()");
        String message = exp.getValue(String.class);
        System.out.println(message);
    }

    @Test
    public void testParse2() {
        Person p = Person.builder().name("John").build();

        SpelExpressionParser parser = new SpelExpressionParser();
        Expression expression = parser.parseExpression("name");
        System.out.println(expression.getValue(p));
    }

    @Test
    public void testParse3() {
        SpelParserConfiguration configuration = new SpelParserConfiguration();
        SpelExpressionParser parser = new SpelExpressionParser();


        Person p = Person.builder().name("John").build();

        Expression expression = parser.parseExpression("name");
        System.out.println(expression.getValue(p));
    }

}
