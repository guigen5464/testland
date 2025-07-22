package work.guigen.knowledge.test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import org.junit.jupiter.api.Test;
import work.guigen.knowledge.test.entity.Select;

public class SqlTest {
    private final XmlMapper _xmlMapper = new XmlMapper();

    @Test
    public void test() throws JsonProcessingException {
        Select select = Select.builder()
                .id("find")
                .resultMap("userMap")
                .sql("""
                        select * from example_abc <where> id = #{id} </where>""")
                .build();
        System.out.println(_xmlMapper.writerWithDefaultPrettyPrinter()
                .writeValueAsString(select));
        ;
    }

}
