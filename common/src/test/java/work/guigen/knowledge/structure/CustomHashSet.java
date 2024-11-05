package work.guigen.knowledge.structure;

import lombok.Data;
import lombok.Getter;

import java.util.*;

//@Data
public class CustomHashSet<T> implements Set<T> {
    @Getter
    private int capacity = 16;
    private int size = 0;
    private double loadFactor = 0.75;
    private ArrayList<LinkedList<T>> loadList;

    public CustomHashSet() {
        loadList = initArrayList(capacity);
    }

    public CustomHashSet(int capacity) {
        this.capacity = capacity;
        loadList = initArrayList(capacity);
    }

    public CustomHashSet(int capacity, double loadFactor) {
        this.capacity = capacity;
        this.loadFactor = loadFactor;
        loadList = initArrayList(capacity);
    }

    /**
     * 根据容量初始化一个list
     */
    ArrayList<LinkedList<T>> initArrayList(int capacity) {
        ArrayList<LinkedList<T>> list = new ArrayList<>(capacity);
        for (int i = 0; i < capacity; i++) {
            list.add(new LinkedList<>());
        }
        return list;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public boolean contains(Object o) {
        int hashcode = o.hashCode();
        int index = hashcode % capacity;
        LinkedList<T> linkedList = loadList.get(index);
        return contains(o, linkedList);
    }

    boolean contains(Object o, LinkedList<T> linkedList) {
        if (linkedList.isEmpty()) {
            return false;
        }
        for (T t1 : linkedList) {
            if (Objects.equals(t1, o)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public Iterator<T> iterator() {
        return null;
    }

    @Override
    public Object[] toArray() {
        return new Object[0];
    }

    @Override
    public <T1> T1[] toArray(T1[] a) {
        return null;
    }

    @Override
    public boolean add(T t) {
        if (needExpand()) {
            expand();
        }
        int hashcode = t.hashCode();
        int index = hashcode % capacity;
        LinkedList<T> linkedList = loadList.get(index);
        addObject(linkedList, t);
        return true;
    }

    void addObject(LinkedList<T> linkedList, T t) {
        if (!contains(t, linkedList)) {
            linkedList.add(t);
            size++;
        }
    }

    public boolean needExpand() {
        return size >= capacity * loadFactor;
    }

    public void expand() {
        capacity = capacity * 2;
        ArrayList<LinkedList<T>> oldLoadList = loadList;
        loadList = initArrayList(capacity);
        for (LinkedList<T> ts : oldLoadList) {
            if (ts != null && !ts.isEmpty()) {
                for (T t : ts) {
                    int hashcode = t.hashCode();
                    int index = hashcode % capacity;
                    LinkedList<T> linkedList = loadList.get(index);
                    linkedList.add(t);
                }
            }
        }
    }

    @Override
    public boolean remove(Object o) {
        int hashcode = o.hashCode();
        int index = hashcode % capacity;
        LinkedList<T> linkedList = loadList.get(index);
        removeObject(linkedList, o);
        return true;
    }

    void removeObject(LinkedList<T> linkedList, Object t) {
        if (contains(t, linkedList)) {
            linkedList.remove(t);
            size--;
        }
    }

    @Override
    public boolean containsAll(Collection<?> c) {
        return false;
    }

    @Override
    public boolean addAll(Collection<? extends T> c) {
        return false;
    }

    @Override
    public boolean retainAll(Collection<?> c) {
        return false;
    }

    @Override
    public boolean removeAll(Collection<?> c) {
        loadList = initArrayList(capacity);
        return true;
    }

    @Override
    public void clear() {
        loadList = initArrayList(capacity);
    }

}
