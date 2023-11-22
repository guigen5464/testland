package work.guigen.knowledge.util;


public class SoftClassUtils {
    public static boolean isPresent(String className) {
        try {
            Class.forName(className);
            return true;
        } catch (Throwable e) {
            return false;
        }
    }

}
