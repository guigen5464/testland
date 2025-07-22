package work.guigen.knowledge.test.entity;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlText;
import lombok.Data;

@Data
public class SomePojo {
    private String field1 = "Hello";
    private String field2 = "jackson";
    @JacksonXmlText
    private String xmlText = "select * from example_abc <where> id = #{id}</where>;";

}
