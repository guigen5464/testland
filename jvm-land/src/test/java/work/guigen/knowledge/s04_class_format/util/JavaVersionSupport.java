package work.guigen.knowledge.s04_class_format.util;

import work.guigen.knowledge.s04_class_format.constant.JavaVersionConstant;
import work.guigen.knowledge.s04_class_format.entity.JavaVersion;

import java.util.Objects;

public class JavaVersionSupport {
    public static JavaVersion parseJavaVersion(JavaVersion javaVersion) {
        if (javaVersion != null) {
            for (JavaVersion version : JavaVersionConstant.JAVA_VERSION_LIST) {
                if (Objects.equals(version.getMajor(), javaVersion.getMajor())) {
                    return version;
                }
            }
        }
        return JavaVersionConstant.JDK_UNKNOWN;
    }

}
