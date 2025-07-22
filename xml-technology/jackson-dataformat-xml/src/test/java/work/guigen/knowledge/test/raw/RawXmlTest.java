package work.guigen.knowledge.test.raw;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import org.junit.jupiter.api.Test;

public class RawXmlTest {
    @Test
    public void test() throws JsonProcessingException {
        XmlMapper xmlMapper = new XmlMapper();
        String xml = xmlMapper.writeValueAsString(
                new RawXmlContent("select * from abc <where> id = #{id}</where>")
//                new RawXmlMap(
//                        new RawXmlContent("select * from abc <where> id = #{id}</where>")
//                )
        );
        System.out.println(xml);

        String xml2 = xmlMapper.writeValueAsString(
                new RawXmlMap(
                        new RawXmlContent("select * from abc <where> id = #{id}</where>")
                )
        );
        System.out.println(xml2);
    }

}
