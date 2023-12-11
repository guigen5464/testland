package work.guigen.util;

import org.junit.jupiter.api.Test;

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

    /**
     * byte[]转U2
     */
    public static Integer bytes2U2(byte[] bytes) {
        return bytes2U2(bytes, 0);
    }

    /**
     * byte[]转U2
     */
    public static Integer bytes2U2(byte[] bytes, int index) {
        if (bytes != null && bytes.length >= 2) {
            return (b2s(bytes[index]) << 8)
                    + b2s(bytes[index + 1]);
        }
        throw new IllegalArgumentException("byte转u2异常.bytes:" + getDisplayedString(bytes, false));
    }

    /**
     * byte[]转U4
     */
    public static Integer bytes2U4(byte[] bytes) {
        return bytes2U4(bytes, 0);
    }

    /**
     * byte[]转U4
     */
    public static Integer bytes2U4(byte[] bytes, int index) {
        if (bytes != null && bytes.length >= 4) {
            return (b2s(bytes[index]) << 24)
                    + (b2s(bytes[index + 1]) << 16)
                    + (b2s(bytes[index + 2]) << 8)
                    + b2s(bytes[index + 3]);
        }
        throw new IllegalArgumentException("byte转u2异常.bytes:" + getDisplayedString(bytes, false));
    }

    public static String byte2Hex(byte b) {
        int bs = b2s(b);
        return int2Hex(bs);
    }

    public static String int2Hex(int i) {
        return digits[i >> 4] + "" + digits[i & 0x0f];
    }

    /**
     * 以16进制方式展示bytes
     */
    public static String getDisplayedString(byte[] bytes, boolean pretty) {
        if (bytes == null) {
            return null;
        }
        char[] chars;
        if (!pretty) {
            chars = new char[bytes.length * 2];
        } else {
            chars = new char[bytes.length * 3];
        }
        for (int i = 0; i < bytes.length; i++) {
            byte b = bytes[i];
            int bs = b2s(b);
            if (!pretty) {
                chars[i * 2] = digits[bs >> 4];
                chars[i * 2 + 1] = digits[bs & 0x0f];
            } else {
                chars[i * 3] = digits[bs >> 4];
                chars[i * 3 + 1] = digits[bs & 0x0f];
                chars[i * 3 + 2] = ' ';
            }
        }
        return new String(chars);
    }

    /**
     * 以16进制方式展示bytes
     */
    public static String getPrettyDisplayedString(byte[] bytes) {
        return getDisplayedString(bytes, true);
    }

    /**
     * 抄自{@code Integer.digits }
     */
    public static final char[] digits = {
            '0', '1', '2', '3', '4', '5',
            '6', '7', '8', '9', 'a', 'b',
            'c', 'd', 'e', 'f', 'g', 'h',
            'i', 'j', 'k', 'l', 'm', 'n',
            'o', 'p', 'q', 'r', 's', 't',
            'u', 'v', 'w', 'x', 'y', 'z'
    };

    /**
     * b转short
     */
    public static int b2s(byte b) {
        return 0xff & b;
    }

    @Test
    public void testGetDisplayedString() {
        byte[] bytes1 = new byte[]{0x1a, 0x15};
        byte[] bytes2 = new byte[]{-0x7f, 0x7a};
        System.out.println(getDisplayedString(bytes1, false));
        System.out.println(getDisplayedString(bytes2, false));
    }

    @Test
    public void testByte() {
        byte b1 = -0x7f;
        byte b2 = 0x7a;
        int b1s = b2s(b1);
        int b2s = b2s(b2);
        System.out.println(b1s >> 4);
        System.out.println(b1s & 0x0f);
        System.out.println(b2s >> 4);
        System.out.println(b2s & 0x0f);
        // -7
        System.out.println(-0x07);
        System.out.println(-0x7f);
        System.out.println(Integer.toHexString(0xff));
        // 0
        System.out.println(0x00);
    }

    @Test
    public void testB2s() {
        byte b1 = -0x7f;
        byte b2 = 0x7a;
        System.out.println(b2s(b1));
        System.out.println(b2s(b2));
        System.out.println(b2s((byte) -0x7f));
        System.out.println(b2s((byte) -0x7f) << 8);
    }

    @Test
    public void testByte2U2() {
        byte[] bytes = new byte[]{-0x7f, 0x7a};
        System.out.println(bytes2U2(bytes));
        bytes = new byte[]{0x00, -0x7a};
        System.out.println(bytes2U2(bytes));
        System.out.println(0x0098);
    }

    @SuppressWarnings("all")
    @Test
    public void testAnd() {
        System.out.println(0x1 & 0x2);
        System.out.println(0x1 & 0x3);
        System.out.println(0x2 & 0x6);
        if ((0x1 & 0x2) != 0) {
            System.out.println(0x1 & 0x2);
        }
        if ((0x1 & 0x3) != 0) {
            System.out.println(0x1 & 0x3);
        }
        if ((0x2 & 0x6) != 0) {
            System.out.println(0x2 & 0x6);
        }
    }

}
