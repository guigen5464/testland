package work.guigen.knowledge.unofficial_jvm.mock;

public class PrintThread extends Thread {
    public static long currentTimeMillis = System.currentTimeMillis();

    @Override
    public void run() {
        while (true) {
            long timeMillis = System.currentTimeMillis() - currentTimeMillis;
            System.out.println("time:" + timeMillis);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

}
