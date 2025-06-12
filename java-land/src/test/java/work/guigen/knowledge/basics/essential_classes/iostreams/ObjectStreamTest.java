package work.guigen.knowledge.basics.essential_classes.iostreams;

import org.junit.jupiter.api.Test;
import work.guigen.knowledge.basics.essential_classes.iostreams.mock.Person;
import work.guigen.mock.DefaultMockers;
import work.guigen.util.ByteUtils;
import work.guigen.util.LongUtils;

import java.io.*;
import java.nio.charset.StandardCharsets;

public class ObjectStreamTest {

    /**
     * Person类要序列化
     */
    @Test
    public void test() {
        String fileName = "./ObjectStreamTest.text";
        Long id = DefaultMockers.idMocker.mock(5);
        String name = DefaultMockers.personNameMocker.mock(5);
        System.out.println(id);
        System.out.println(name);
        Person p = Person.builder()
                .id(id)
                .name(name).build();
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            fos = new FileOutputStream(fileName);
            oos = new ObjectOutputStream(fos);
            oos.writeObject(p);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                if (oos != null) {
                    oos.close();
                }
                if (fos != null) {
                    fos.close();
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        testRead(fileName);
    }

    public void testRead(String fileName) {
        try {
            FileInputStream fileInputStream = new FileInputStream(fileName);
            BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream);
            byte[] bytes = bufferedInputStream.readAllBytes();
            System.out.println(ByteUtils.getPrettyDisplayedString(bytes));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * {@link java.io.ObjectStreamField#getTypeCode}
     */
    @Test
    public void testBytes() {
        String className = "work.guigen.knowledge.basics.essential_classes.iostreams.mock.Person";
        System.out.println(ByteUtils.getPrettyDisplayedString(className.getBytes(StandardCharsets.UTF_8)));
        String address = "address";
        System.out.println(ByteUtils.getPrettyDisplayedString(address.getBytes(StandardCharsets.UTF_8)));
        String a = "Ljava/lang/String;";
        System.out.println(ByteUtils.getPrettyDisplayedString(a.getBytes(StandardCharsets.UTF_8)));
        a = "id";
        System.out.println(ByteUtils.getPrettyDisplayedString(a.getBytes(StandardCharsets.UTF_8)));
        a = "Ljava/lang/Long";
        System.out.println(ByteUtils.getPrettyDisplayedString(a.getBytes(StandardCharsets.UTF_8)));
        a = "name";
        System.out.println(ByteUtils.getPrettyDisplayedString(a.getBytes(StandardCharsets.UTF_8)));
        a = "java.lang.Long";
        System.out.println(ByteUtils.getPrettyDisplayedString(a.getBytes(StandardCharsets.UTF_8)));
        a = "java.lang.Number";
        System.out.println(ByteUtils.getPrettyDisplayedString(a.getBytes(StandardCharsets.UTF_8)));
        a = "乌沁晴";
        System.out.println(ByteUtils.getPrettyDisplayedString(a.getBytes(StandardCharsets.UTF_8)));
        long uid = 7000692569490523694L;
        System.out.println(ByteUtils.getPrettyDisplayedString(LongUtils.long2Bytes(uid)));
        // typecode L
        byte typeCode = 0x4c;
        System.out.println((char) typeCode);
        // Long类的uid
        uid = 4290774380558885855L;
        // typecode  J  long
        typeCode = 0x4a;
        System.out.println((char) typeCode);
        a = "value";
        System.out.println(ByteUtils.getPrettyDisplayedString(a.getBytes(StandardCharsets.UTF_8)));
        // Number类的uid
        uid = -8742448824652078965L;
        System.out.println(ByteUtils.getPrettyDisplayedString(LongUtils.long2Bytes(uid)));

    }

}
