package work.guigen.knowledge.t03_fluent;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


/**
 * Fluent API（流式API）
 *
 * @since 2.0.0
 */
public class FluentTest {
    Logger logger = LoggerFactory.getLogger(FluentTest.class);

    @Test
    public void test1() {
        logger.atInfo().log("Hello world.");
        // 等价于
        logger.info("Hello world.");
    }

    @Test
    public void test2() {
        int newT = 15;
        int oldT = 16;

        // using traditional API
        logger.info("Temperature set to {}. Old value was {}.", newT, oldT);

        // using fluent API, log message with arguments
        logger.atInfo().log("Temperature set to {}. Old value was {}.", newT, oldT);

        // using fluent API, add arguments one by one and then log message
        logger.atInfo().setMessage("Temperature set to {}. Old value was {}.").addArgument(newT).addArgument(oldT).log();

        // using fluent API, add one argument with a Supplier and then log message with one more argument.
        // Assume the method t16() returns 16.
        logger.atInfo().setMessage("Temperature set to {}. Old value was {}.").addArgument(() -> t16()).addArgument(oldT).log();
    }

    public Integer t16() {
        return 16;
    }

    @Test
    public void test3() {
        int newT = 15;
        int oldT = 16;

        // using classical API
        logger.info("oldT={} newT={} Temperature changed.", oldT, newT);

        // using fluent API
        logger.atInfo().setMessage("Temperature changed.").addKeyValue("oldT", oldT).addKeyValue("newT", newT).log();
//        logger.atInfo().setMessage("Temperature changed.").addKeyValue("newT", newT).log();
    }


}
