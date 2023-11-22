package work.guigen.knowledge.basics.mock;

public class BasicPersonInformationPrinter implements PersonInformationPrinter<String> {
    @Override
    public String print(Long id, Integer age, String name, String address) {
        return "id:" + id
                + ", age:" + age
                + ", name:" + name
                + ", address:" + address;
    }

}
