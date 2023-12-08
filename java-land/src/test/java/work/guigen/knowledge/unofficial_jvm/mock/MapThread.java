package work.guigen.knowledge.unofficial_jvm.mock;

import java.util.HashMap;
import java.util.Map;

public class MapThread extends Thread {
    public static Map<Long, byte[]> map = new HashMap<>();

    @Override
    public void run() {
        try {
            while (true) {
                if (map.size() * 512 / 1024 / 1024 >= 400) {
                    System.out.println("准备清理:" + map.size());
                    map.clear();
                }
                for (int i = 0; i < 1024; i++) {
                    map.put(System.nanoTime(), new byte[512]);
                }
            }
        } catch (Throwable e) {
            e.printStackTrace();
        }
    }

}
