package work.guigen.util;

public class ByteUtil {
    /**
     * byte[]转Byte[]
     */
    public static Byte[] b2B(byte[] bytes) {
        if (bytes != null) {
            Byte[] byteArray = new Byte[bytes.length];
            for (int i = 0; i < bytes.length; i++) {
                byteArray[i] = bytes[i];
            }
            return byteArray;
        }
        return null;
    }

}
