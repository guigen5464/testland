package work.guigen.knowledge.basics.collections;

import org.junit.jupiter.api.Test;

import java.util.SortedSet;
import java.util.TreeSet;

public class SortedSetTest {

    @Test
    public void testSortedSet() {
        SortedSet<Integer> sortedSet = new TreeSet<>();
        sortedSet.add(3);
        sortedSet.add(6);
        sortedSet.add(5);
        sortedSet.add(2);
        sortedSet.add(1);
        for (Integer integer : sortedSet) {
            System.out.println(integer);
        }
    }

}
