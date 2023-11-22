package work.guigen.knowledge.log;

import java.util.logging.Level;
import java.util.logging.Logger;

public class JavaUtilLog implements Log {
    private Logger logger;

    public JavaUtilLog(Logger logger) {
        this.logger = logger;
    }

    @Override
    public void debug(String message) {
        logger.log(Level.CONFIG, message);
    }

    @Override
    public void info(String message) {
        logger.log(Level.INFO, message);
    }

    @Override
    public void error(String message) {
        logger.log(Level.SEVERE, message);
    }

    @Override
    public void printLogMessage() {
        logger.info(logger.getClass().getCanonicalName());
    }

}
