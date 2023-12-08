package work.guigen.knowledge.unofficial_jvm;

import net.sf.cglib.core.KeyFactory;
import org.junit.jupiter.api.Test;

public class PermTest {

    /**
     * main方法修改参数的时候要选择"Add VM Option"
     * -XX:PermSize=5m -XX:MaxPermSize=20m
     * 这里暂时没做
     */
    @Test
    public void test() {
        for (int i = 0; i < 100_000; i++) {
        }
    }

    /**
     * --add-opens java.base/java.lang=ALL-UNNAMED
     */
//    @Test
    public void testCreateBean() {
        MyFactory f = (MyFactory) KeyFactory.create(MyFactory.class);
        Object key1 = f.newInstance(20, new char[]{'a', 'b'}, "hello");
        Object key2 = f.newInstance(20, new char[]{'a', 'b'}, "hello");
        Object key3 = f.newInstance(20, new char[]{'a', '_'}, "hello");
        System.out.println(key1.equals(key2));
        System.out.println(key2.equals(key3));
    }

    private interface MyFactory {
        public Object newInstance(int a, char[] b, String d);
    }

}
