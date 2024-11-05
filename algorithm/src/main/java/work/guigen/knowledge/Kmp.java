package work.guigen.knowledge;

import lombok.Getter;

/**
 * Kmp算法
 */
public class Kmp {
    private char[] chars = new char[]{'a', 'b', 'c', 'd', 'a', 'b', 'c', 'a', 'b', 'c', 'd', 'a', 'b', 'c'};
    @Getter
    private int[] next = new int[chars.length];

    public void calculate() {
        next[0] = -1;
        for (int i = 1; i < chars.length; i++) {
            int previousNext = next[i];
            while (chars[i] != chars[previousNext] && previousNext != 0) {
                previousNext = next[previousNext];
            }
            if (previousNext == 0) {
                next[i + 1] = 0;
            } else {
                next[i + 1] = next[i] + 1;
            }
        }
//        char c = chars[i];
//        int previousNext = next[i - 1];
//        if (previousNext != 0) {
//            if (chars[i] == chars[previousNext]) {
//                next[i] = previousNext + 1;
//            } else {
//                next[i] = next[]
//            }
//        }
    }

    public static void main(String[] args) {
        Kmp kmp = new Kmp();
        kmp.calculate();
        for (int i : kmp.getNext()) {
            System.out.print(i + "\t");
        }
    }

}
