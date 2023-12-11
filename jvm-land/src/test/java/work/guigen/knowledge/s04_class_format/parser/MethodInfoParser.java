package work.guigen.knowledge.s04_class_format.parser;

import lombok.SneakyThrows;
import work.guigen.knowledge.s04_class_format.util.ParserSupport;

import java.io.InputStream;

public class MethodInfoParser {

    @SneakyThrows
    public static void parseMethodInfo(InputStream is) {
        MethodAccessFlagParser.parseMethodAccessFlag(is);
        int nameIndex = ParserSupport.readU2(is);
        int descriptorIndex = ParserSupport.readU2(is);
        int attributesCount = ParserSupport.readU2(is);
        System.out.println("nameIndex:\t" + nameIndex);
        System.out.println("name:\t" + CpInfoParser.constantPool[nameIndex]);
        System.out.println("descriptorIndex:\t" + descriptorIndex);
        System.out.println("attributesCount:\t" + attributesCount);
        for (int i = 0; i < attributesCount; i++) {
            AttributeInfoParser.parseAttributeInfo(is);
        }
        System.out.println();
    }

}
