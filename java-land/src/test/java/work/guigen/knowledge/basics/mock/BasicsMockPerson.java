package work.guigen.knowledge.basics.mock;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BasicsMockPerson {
    private Long id;
    private Integer age;
    private String name;
    private String address;

    public <T> void print(PersonInformationPrinter<T> printer) {
        System.out.println(printer.print(id, age, name, address));
    }

}
