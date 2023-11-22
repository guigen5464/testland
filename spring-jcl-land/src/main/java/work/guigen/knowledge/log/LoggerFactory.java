package work.guigen.knowledge.log;


import org.apache.logging.log4j.LogManager;
import org.slf4j.simple.SimpleLoggerFactory;
import work.guigen.knowledge.util.SoftClassUtils;

import java.util.logging.Logger;

public class LoggerFactory {
    public static Log createLog(String name) {
        if (SoftClassUtils.isPresent("org.slf4j.simple.SimpleLoggerFactory")) {
            return Slf4jAdapter.createLog(name);
        } else if (SoftClassUtils.isPresent("org.slf4j.simple.SimpleLoggerFactory")) {
            return Log4jAdapter.createLog(name);
        } else {
            return JavaUtilLogAdapter.createLog(name);
        }
    }

    public static class Slf4jAdapter {
        public static Log createLog(String name) {
            return new Slf4jLog(new SimpleLoggerFactory().getLogger(name));
        }
    }

    public static class Log4jAdapter {
        public static Log createLog(String name) {
            return new Log4jLog(LogManager.getLogger(name));
        }
    }

    public static class JavaUtilLogAdapter {
        public static Log createLog(String name) {
            return new JavaUtilLog(Logger.getLogger(name));
        }
    }

}
