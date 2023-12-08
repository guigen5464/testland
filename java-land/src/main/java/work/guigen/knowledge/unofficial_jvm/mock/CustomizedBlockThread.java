package work.guigen.knowledge.unofficial_jvm.mock;

import lombok.SneakyThrows;

public class CustomizedBlockThread extends Thread {
    public static int index = 0;

    public CustomizedBlockThread(String name) {
        super(name);
    }

    @SneakyThrows
    @Override
    public void run() {
        while (true) {
            for (int i = 0; i < 10; i++) {
                index++;
                System.out.println(index);
            }
            Thread.sleep(1000);
        }
    }

}
