package work.guigen.knowledge.log;


import org.apache.logging.log4j.Logger;

public class Log4jLog implements Log {
    private Logger logger;

    public Log4jLog(Logger logger) {
        this.logger = logger;
    }

    @Override
    public void debug(String message) {
        logger.debug(message);
    }

    @Override
    public void info(String message) {
        logger.info(message);
    }

    @Override
    public void error(String message) {
        logger.error(message);
    }

    @Override
    public void printLogMessage() {
        logger.info(logger.getClass().getCanonicalName());
    }


}
