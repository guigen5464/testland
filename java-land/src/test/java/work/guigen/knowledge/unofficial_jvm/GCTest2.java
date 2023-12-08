package work.guigen.knowledge.unofficial_jvm;

public class GCTest2 {

    /**
     * main方法修改参数的时候要选择"Add VM Option"
     * -Xmx20m -Xms20m -Xmn1m -XX:+PrintGCDetails
     * -Xmx20m -Xms20m -Xmn15m -XX:+PrintGCDetails
     */
    public static void main(String[] args) {
        byte[] b;
        for (int i = 0; i < 10; i++) {
            b = new byte[1024 * 1024];
        }
    }

}
