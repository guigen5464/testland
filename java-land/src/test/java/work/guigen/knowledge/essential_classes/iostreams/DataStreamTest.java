package work.guigen.knowledge.essential_classes.iostreams;

import org.junit.jupiter.api.Test;

import java.io.*;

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
            os.writeUTF("hello world");
            os.writeInt(1234);
            os.writeLong(12346L);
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
            for (byte aByte : bytes) {
                System.out.println(aByte);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

}
