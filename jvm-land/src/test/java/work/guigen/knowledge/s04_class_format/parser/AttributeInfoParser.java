package work.guigen.knowledge.s04_class_format.parser;

import lombok.SneakyThrows;
import work.guigen.knowledge.s04_class_format.util.ParserSupport;

import java.io.InputStream;

public class AttributeInfoParser {

    @SneakyThrows
    public static void parseAttributeInfo(InputStream is) {
        int attributeNameIndex = ParserSupport.readU2(is);
        int attributeLength = ParserSupport.readU4(is);
        String attributeInfo = ParserSupport.readUTF8(is, attributeLength);
        System.out.println("attributeNameIndex:\t" + attributeNameIndex);
        System.out.println("attributeLength:\t" + attributeLength);
        System.out.println("attributeInfo:\t" + attributeInfo);
    }

}
