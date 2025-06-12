package work.guigen.knowledge.basics.collections;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ListTest {

    @Test
    public void test() {
        List<Integer> list = new ArrayList<>(getList());
        Collections.shuffle(list);
        System.out.println(list);
        //
        list = new ArrayList<>(getList());
        Collections.reverse(list);
        System.out.println(list);
        //
        list = new ArrayList<>(getList());
        Collections.rotate(list, 3);
        System.out.println(list);
        //
        list = new ArrayList<>(getList());
        Collections.swap(list, 3, 5);
        System.out.println(list);
        //
        list = new ArrayList<>(getList());
        Collections.replaceAll(list, 3, 5);
        System.out.println(list);
        //
        list = new ArrayList<>(getList());
        Collections.fill(list, 6);
        System.out.println(list);
        // copy 略
        //
        list = new ArrayList<>(List.of(1, 3, 4, 5, 6, 7));
        int result = Collections.binarySearch(list, 6);
        System.out.println(result);
    }

    public List<Integer> getList() {
        return List.of(1, 3, 5, 7, 4, 2);
    }

}
