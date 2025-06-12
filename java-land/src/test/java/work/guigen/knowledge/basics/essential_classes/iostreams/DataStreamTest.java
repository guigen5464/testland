package work.guigen.knowledge.basics.essential_classes.iostreams;

import org.junit.jupiter.api.Test;
import work.guigen.util.ByteUtils;
import work.guigen.util.IntUtils;
import work.guigen.util.LongUtils;

import java.io.*;
import java.nio.charset.StandardCharsets;

public class DataStreamTest {
    @Test
    public void testData() {
        String filePath = "./temp.text";
        FileOutputStream fileOutputStream = null;
        DataOutputStream os = null;
        try {
            fileOutputStream = new FileOutputStream(filePath);
            os = new DataOutputStream(fileOutputStream);
            os.writeBoolean(true);
            // 00 0b 表示的是长度
            os.writeUTF("hello world");
            os.writeInt(1234);
            os.writeLong(12346L);
            byte[] helloWorldBytes = "hello world".getBytes(StandardCharsets.UTF_8);
            System.out.println(ByteUtils.getPrettyDisplayedString(helloWorldBytes));
            System.out.println(IntUtils.int2Hex(1234));
            System.out.println(LongUtils.long2Hex(12346L));
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                if (fileOutputStream != null) {
                    fileOutputStream.close();
                }
                if (os != null) {
                    os.close();
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(filePath);
            BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream);
            byte[] bytes = bufferedInputStream.readAllBytes();
            System.out.println(ByteUtils.getPrettyDisplayedString(bytes));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    @Test
    public void testByte() {
        System.out.println(IntUtils.int2Hex(1234, true));
    }

}
