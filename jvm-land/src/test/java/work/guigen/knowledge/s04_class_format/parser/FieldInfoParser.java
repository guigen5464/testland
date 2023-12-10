package work.guigen.knowledge.s04_class_format.parser;

import lombok.SneakyThrows;
import work.guigen.knowledge.s04_class_format.util.ParserSupport;

import java.io.InputStream;

public class FieldInfoParser {

    @SneakyThrows
    public static void parseFieldInfo(InputStream is) {
        FieldAccessFlagParser.parseFieldAccessFlag(is);
        int nameIndex = ParserSupport.readU2(is);
        int descriptorIndex = ParserSupport.readU2(is);
        int attributesCount = ParserSupport.readU2(is);
        System.out.println("nameIndex:\t" + nameIndex);
        System.out.println("descriptorIndex:\t" + descriptorIndex);
        System.out.println("attributesCount:\t" + attributesCount);
        for (int i = 0; i < attributesCount; i++) {
            AttributeInfoParser.parseAttributeInfo(is);
        }
        System.out.println();
    }

}
