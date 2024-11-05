package work.guigen.knowledge.structure;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;

public class CustomHashSetTest {

    @Test
    public void test() {
        CustomHashSet<Integer> customHashSet = new CustomHashSet<>();
        for (int i = 0; i < 100; i++) {
            customHashSet.add(i);
        }
        System.out.println(customHashSet);
    }


    @Test
    public void test2() {
        HashSet<Integer> hashSet = new HashSet<>();
        System.out.println(hashSet);
        HashMap<Integer, Integer> hashMap = new HashMap<Integer, Integer>();
        hashMap.put(1, 1);
        System.out.println(hashMap);
    }

}
