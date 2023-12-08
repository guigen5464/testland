package work.guigen.knowledge.unofficial_jvm;

import work.guigen.knowledge.unofficial_jvm.mock.MapThread;
import work.guigen.knowledge.unofficial_jvm.mock.PrintThread;

public class StopTheWorldTest {

    /**
     * -Xmx512M -Xms512M -XX:+UseSerialGC -Xlog:gc:./gc.log -XX:+PrintGCDetails -Xmn1m -XX:PretenureSizeThreshold=50 -XX:MaxTenuringThreshold=1
     * -Xmx512M -Xms512M -XX:+UseSerialGC -Xlog:gc:./gc.log -Xmn1m -XX:PretenureSizeThreshold=50 -XX:MaxTenuringThreshold=1
     */
    public static void main(String[] args) {
        PrintThread printThread = new PrintThread();
        MapThread mapThread = new MapThread();
        printThread.start();
        mapThread.start();
    }

}
