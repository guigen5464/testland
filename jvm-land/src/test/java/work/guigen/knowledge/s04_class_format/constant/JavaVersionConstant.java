package work.guigen.knowledge.s04_class_format.constant;

import work.guigen.knowledge.s04_class_format.entity.JavaVersion;

import java.util.List;

public class JavaVersionConstant {

    public static final JavaVersion JDK_6 = new JavaVersion( 50);
    public static final JavaVersion JDK_7 = new JavaVersion(51);
    public static final JavaVersion JDK_8 = new JavaVersion(52);
    public static final JavaVersion JDK_9 = new JavaVersion(53);
    public static final JavaVersion JDK_10 = new JavaVersion(54);
    public static final JavaVersion JDK_11 = new JavaVersion(55);
    public static final JavaVersion JDK_12 = new JavaVersion(56);
    public static final JavaVersion JDK_13 = new JavaVersion(57);
    public static final JavaVersion JDK_14 = new JavaVersion(58);
    public static final JavaVersion JDK_15 = new JavaVersion(59);
    public static final JavaVersion JDK_16 = new JavaVersion(60);
    public static final JavaVersion JDK_17 = new JavaVersion(61);
    public static final JavaVersion JDK_18 = new JavaVersion(62);
    public static final JavaVersion JDK_19 = new JavaVersion(63);
    public static final JavaVersion JDK_20 = new JavaVersion(64);
    public static final JavaVersion JDK_21 = new JavaVersion(65);
    public static final JavaVersion JDK_UNKNOWN = new JavaVersion();

    public static final List<JavaVersion> JAVA_VERSION_LIST = List.of(
            JDK_6, JDK_7, JDK_8, JDK_9, JDK_10,
            JDK_11, JDK_12, JDK_13, JDK_14, JDK_15,
            JDK_16, JDK_17, JDK_18, JDK_19, JDK_20,
            JDK_21
    );

}
