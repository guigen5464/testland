package work.guigen.knowledge.basics.mock;

public interface PersonInformationPrinter<T> {
    T print(Long id, Integer age, String name, String address);

}
