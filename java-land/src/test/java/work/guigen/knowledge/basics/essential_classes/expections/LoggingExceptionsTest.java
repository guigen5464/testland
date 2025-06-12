package work.guigen.knowledge.basics.essential_classes.expections;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.Logger;

public class LoggingExceptionsTest {
    @Test
    public void test() {
        try {
            Handler handler = new FileHandler("OutFile.log");
            Logger.getLogger("").addHandler(handler);
            System.out.println(1 / 0);
        } catch (IOException | RuntimeException e) {
            Logger logger = Logger.getLogger("work.guigen.knowledge.basics.essential_classes");
            for (StackTraceElement stackTraceElement : e.getStackTrace()) {
                logger.log(Level.WARNING, stackTraceElement.getMethodName());
            }
        }
    }

}
