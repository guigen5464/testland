package work.guigen.knowledge.s04_class_format.util;

import lombok.SneakyThrows;
import work.guigen.util.JvmByteUtils;

import java.io.InputStream;

import static java.nio.charset.StandardCharsets.UTF_8;

public class ParserSupport {

    /**
     * <a href="https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-4.html#jvms-4.4.7">解析UTF8</a>
     */
    @SneakyThrows
    public static int readU1(InputStream is) {
        return is.read();
    }

    /**
     * <a href="https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-4.html#jvms-4.4.7">解析UTF8</a>
     */
    @SneakyThrows
    public static int readU2(InputStream is) {
        byte[] bytes = is.readNBytes(2);
        return JvmByteUtils.bytes2U2(bytes);
    }

    /**
     * <a href="https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-4.html#jvms-4.4.7">解析UTF8</a>
     */
    @SneakyThrows
    public static int readU4(InputStream is) {
        byte[] bytes = is.readNBytes(4);
        return JvmByteUtils.bytes2U4(bytes);
    }

    /**
     * 读取字符串
     */
    @SneakyThrows
    public static String readUTF8(InputStream is, int length) {
        byte[] bytes = is.readNBytes(length);
        return new String(bytes, UTF_8);
    }

    @SneakyThrows
    public static byte[] readBytes(InputStream is, int length) {
        return is.readNBytes(length);
    }

}
