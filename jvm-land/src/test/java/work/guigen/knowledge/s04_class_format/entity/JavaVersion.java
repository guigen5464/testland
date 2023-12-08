package work.guigen.knowledge.s04_class_format.entity;

import lombok.Getter;

@Getter
public enum JavaVersion {
    JDK_6(50), JDK_7(51), JDK_8(52), JDK_9(53),
    JDK_10(54), JDK_11(55), JDK_12(56), JDK_13(57),
    JDK_14(58), JDK_15(59), JDK_16(60), JDK_17(61),
    JDK_18(62), JDK_19(63), JDK_20(64), JDK_21(65),
    JDK_UNKNOWN(0);

    private Integer major;
    private Integer minor;

    JavaVersion(Integer major) {
        this.major = major;
    }

    JavaVersion(Integer major, Integer minor) {
        this.major = major;
        this.minor = minor;
    }

}
