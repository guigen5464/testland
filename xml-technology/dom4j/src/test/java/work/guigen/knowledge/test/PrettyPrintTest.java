package work.guigen.knowledge.test;

import org.dom4j.Document;
import org.dom4j.io.OutputFormat;
import org.dom4j.io.XMLWriter;
import org.junit.jupiter.api.Test;

import java.io.FileWriter;
import java.io.IOException;

public class PrettyPrintTest {
    @Test
    public void testPrettyPrint() {
//        StringWriter stringWriter = new StringWriter();
//        stringWriter.write();
        try {
            OutputFormat format = OutputFormat.createPrettyPrint();
            XMLWriter xmlWriter = new XMLWriter(format);
            Document document = new Foo().createDocument();
            xmlWriter.write(document);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void write(Document document) throws IOException {
        // lets write to a file
        try (FileWriter fileWriter = new FileWriter("output.xml")) {
            XMLWriter writer = new XMLWriter(fileWriter);
            writer.write(document);
            writer.close();
        }


//        // Pretty print the document to System.out
//        OutputFormat format = OutputFormat.createPrettyPrint();
//        writer = new XMLWriter(System.out, format);
//        writer.write( document );
//
//        // Compact format to System.out
//        format = OutputFormat.createCompactFormat();
//        writer = new XMLWriter(System.out, format);
//        writer.write(document);
//        writer.close();
    }
}