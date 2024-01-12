package work.guigen.tool.javacc.example1;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

public class ExampleTest {
    @Test
    public void test() throws ParseException {
        String content = "{{{}}}";
        InputStream inputStream = new ByteArrayInputStream(content.getBytes());
        Example parser = new Example(inputStream);
        parser.Input();
    }

}
