package work.guigen.knowledge.log;

import org.junit.jupiter.api.Test;

public class LoggerFactoryTest {
    @Test
    public void testLog() {
        String logName = LoggerFactoryTest.class.getName();
        Log log = LoggerFactory.createLog(logName);
        log.info("hello");
        log.printLogMessage();
    }

    @Test
    public void testAdapter() {
        LoggerFactory.JavaUtilLogAdapter.createLog(this.getClass().getCanonicalName()).printLogMessage();
        System.out.println("\n");
        LoggerFactory.Slf4jAdapter.createLog(this.getClass().getCanonicalName()).printLogMessage();
        System.out.println("\n");
        LoggerFactory.Log4jAdapter.createLog(this.getClass().getCanonicalName()).printLogMessage();
    }

}
