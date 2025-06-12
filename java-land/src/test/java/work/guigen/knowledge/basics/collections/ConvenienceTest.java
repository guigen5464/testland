package work.guigen.knowledge.basics.collections;

import org.junit.jupiter.api.Test;

import java.util.*;

public class ConvenienceTest {

    @Test
    public void test() {
        List<Integer> list = new ArrayList<>(Collections.nCopies(5, 3));
        System.out.println(list);
    }

    @Test
    public void test2() {
        Map<Integer, String> map = new HashMap<>();
        map.put(3, "5");
        map.put(4, "6");
        map.put(5, "7");
        map.put(6, "8");
        map.values().remove("8");
        System.out.println(map);
    }

}
