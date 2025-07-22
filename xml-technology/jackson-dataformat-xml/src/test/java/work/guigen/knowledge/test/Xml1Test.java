package work.guigen.knowledge.test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import org.junit.jupiter.api.Test;
import work.guigen.knowledge.test.entity.OtherPojo;
import work.guigen.knowledge.test.entity.Simple;
import work.guigen.knowledge.test.entity.SomePojo;

import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLOutputFactory;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamWriter;
import java.io.IOException;
import java.io.StringWriter;

public class Xml1Test {
    @Test
    public void test1() throws JsonProcessingException {
        XmlMapper mapper = new XmlMapper();
        // configure settings
//        XmlMapper mapper = XmlMapper.builder()
//                .defaultUseWrapper(false)
//                // enable/disable Features, change AnnotationIntrospector
//                .build();
        String xml = mapper.writeValueAsString(new Simple());

// or
//        mapper.writeValue(new File("/tmp/stuff.xml"), new Simple());

        System.out.println(xml);
    }

    @Test
    public void test2() throws XMLStreamException, IOException {
        // First create Stax components we need
        XMLInputFactory xmlInputFactory = XMLInputFactory.newFactory();
        XMLOutputFactory xmlOutputFactory = XMLOutputFactory.newFactory();
        StringWriter out = new StringWriter();
        XMLStreamWriter sw = xmlOutputFactory.createXMLStreamWriter(out);


// then Jackson components
        XmlMapper mapper = new XmlMapper(xmlInputFactory);
//        mapper.writer().with(SerializationFeature.INDENT_OUTPUT);
//        ObjectWriter writer = mapper.writerWithDefaultPrettyPrinter();

        sw.writeStartDocument();
        sw.writeStartElement("root");

// Write whatever content POJOs...
        SomePojo value1 = new SomePojo();
        OtherPojo value2 = new OtherPojo();
        mapper.writeValue(sw, "\n");
        mapper.writeValue(sw, value1);
        mapper.writeValue(sw, "\n");
        mapper.writeValue(sw, value2);
        mapper.writeValue(sw, "\n");
        sw.writeCharacters("select * from abc <where> id = #{id}</where>");
        mapper.writeValue(sw, "\n");
        sw.writeEmptyElement("select * from abc <where> id = #{id}</where>");
        mapper.writeValue(sw, "\n");
        mapper.writeValue(sw, "\n");
        sw.writeEmptyElement("---------------------");
//        mapper.writeValueAsString("select * from abc <where> id = #{id}</where>");
        mapper.writeValue(sw, "\n");
// and/or regular Stax output
        sw.writeComment("Some insightful commentary here");
        sw.writeEndElement();
        sw.writeEndDocument();

        System.out.println(out);
    }

}
