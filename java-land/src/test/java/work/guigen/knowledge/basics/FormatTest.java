package work.guigen.knowledge.basics;

import org.junit.jupiter.api.Test;

import java.text.DecimalFormat;
import java.util.Date;

/**
 * <a href="https://docs.oracle.com/javase/tutorial/java/data/numberformat.html">...</a>
 */
public class FormatTest {

    @Test
    public void test() {
        String format = "%1$+010.3f    %2$tF %2$tD";
        System.out.printf((format) + "%n", 123.0, new Date());
        System.out.printf((format) + "%n", -123.456788, new Date());
    }

    @Test
    public void testDecimal() {
        System.out.println(decimalFormat("##,###,##.###", 123));
        System.out.println(decimalFormat("##,###,##.###", -123.123));
        System.out.println(decimalFormat("00,000,00.###", 0.123));
        System.out.println(decimalFormat("##,###,##.000", 123));
    }

    public String decimalFormat(String format, double value) {
        DecimalFormat decimalFormat = new DecimalFormat(format);
        return decimalFormat.format(value);
    }

}
