package work.guigen.knowledge.ioc.java_based.mock;

public interface MyService {
    default void doStuff() {
        System.out.println("do stuff");
    }

}
