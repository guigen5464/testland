package work.guigen.knowledge.unofficial_jvm;

import lombok.SneakyThrows;
import work.guigen.knowledge.unofficial_jvm.mock.CustomizedBlockThread;

public class BlockThreadTest {
    @SneakyThrows
    public static void main(String[] args) {
        Thread thread = new CustomizedBlockThread("阻塞线程001");
        thread.start();
        Thread.sleep(60 * 60 * 1000);
    }

}
