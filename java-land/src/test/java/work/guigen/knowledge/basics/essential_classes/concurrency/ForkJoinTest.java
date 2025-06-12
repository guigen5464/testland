package work.guigen.knowledge.basics.essential_classes.concurrency;


import work.guigen.knowledge.basics.essential_classes.concurrency.mock.ForkBlur;

import java.util.concurrent.ForkJoinPool;

public class ForkJoinTest {
    public static void main(String[] args) {
        // source image pixels are in src
        // destination image pixels are in dst
        int[] src = new int[]{123, 456, 789, 123, 421, 515, 342, 6432, 6, 432643, 26, 326, 32425};
        int[] dst = new int[src.length];
        ForkBlur fb = new ForkBlur(src, 0, src.length, dst);
        ForkJoinPool pool = new ForkJoinPool();
        pool.invoke(fb);
        // 上面是同步还是异步的？是否需要等待结果？
        for (int i : dst) {
            System.out.println(i);
        }
    }

}
