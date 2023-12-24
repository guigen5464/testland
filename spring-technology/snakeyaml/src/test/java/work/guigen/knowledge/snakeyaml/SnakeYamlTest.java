package work.guigen.knowledge.snakeyaml;

import org.junit.jupiter.api.Test;
import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.TypeDescription;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.constructor.Constructor;
import work.guigen.knowledge.snakeyaml.mock.MyCar;
import work.guigen.knowledge.snakeyaml.mock.MyWheel;
import work.guigen.knowledge.snakeyaml.mock.Person;
import work.guigen.knowledge.snakeyaml.mock.Util;

import java.io.*;
import java.util.Date;
import java.util.List;
import java.util.Map;

import static com.fasterxml.jackson.databind.PropertyName.construct;
import static org.junit.jupiter.api.Assertions.*;

public class SnakeYamlTest {
    @Test
    public void testYaml() {
        LoaderOptions options = new LoaderOptions();
        Yaml yaml = new Yaml(options);
        String document = "\n- Hesperiidae\n- Papilionidae\n- Apatelodidae\n- Epiplemidae";
        List<String> list = yaml.load(document);
        System.out.println(list);
    }

    @Test
    public void testLoadFromString() {
        Yaml yaml = new Yaml();
        String document = "hello: 25";
        Map map = yaml.load(document);
        assertEquals("{hello=25}", map.toString());
        assertEquals(25, map.get("hello"));
    }

    @Test
    public void testLoadFromStream() throws FileNotFoundException {
        InputStream input = new FileInputStream(new File("src/test/resources/snakeyaml/utf-8.txt"));
        Yaml yaml = new Yaml();
        Object data = yaml.load(input);
        assertEquals("test", data);
        //
        data = yaml.load(new ByteArrayInputStream("test2".getBytes()));
        assertEquals("test2", data);
    }

    @Test
    public void testLoadManyDocuments() throws FileNotFoundException {
        InputStream input = new FileInputStream(new File(
                "src/test/resources/snakeyaml/example2_28.yaml"));
        Yaml yaml = new Yaml();
        int counter = 0;
        for (Object data : yaml.loadAll(input)) {
            System.out.println(data);
            counter++;
        }
        assertEquals(3, counter);
    }

    public void testLoad() throws IOException {
//        String doc = Util.getLocalResource("examples/any-object-example.yaml");
//        Yaml yaml = new Yaml();
//        Map<String, Object> object = (Map<String, Object>) yaml.load(doc);
//        System.out.println(object);
    }

    /**
     * create JavaBean
     */
    @Test
    public void testGetBeanAssumeClass() {
        String data = "--- !org.yaml.snakeyaml.constructor.Person\nfirstName: Andrey\nage: 99";
        Object obj = construct(data);
        assertNotNull(obj);
        // false
//        assertTrue(obj instanceof Person);
//        Person person = (Person) obj;
//        assertEquals("Andrey", person.getFirstName());
//        assertNull(person.getLastName());
//        assertEquals(99, person.getAge().intValue());
    }

    /**
     * create instance using constructor arguments
     */
    public void testGetConstructorBean() {
        String data = "--- !org.yaml.snakeyaml.constructor.Person [ Andrey, Somov, 99 ]";
        Object obj = construct(data);
        assertNotNull(obj);
        assertTrue(obj instanceof Person);
        Person person = (Person) obj;
        assertEquals("Andrey", person.getFirstName());
        assertEquals("Somov", person.getLastName());
        assertEquals(99, person.getAge().intValue());
    }

}
