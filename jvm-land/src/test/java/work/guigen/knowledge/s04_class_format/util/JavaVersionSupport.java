package work.guigen.knowledge.s04_class_format.util;

import work.guigen.knowledge.s04_class_format.entity.JavaVersion;
import work.guigen.knowledge.s04_class_format.entity.JavaVersionShadow;

import java.util.Objects;

public class JavaVersionSupport {
    public static JavaVersion parseJavaVersion(JavaVersionShadow shadow) {
        if (shadow != null) {
            for (JavaVersion version : JavaVersion.values()) {
                if (Objects.equals(version.getMajor(), shadow.getMajor())) {
                    return version;
                }
            }
        }
        return JavaVersion.JDK_UNKNOWN;
    }

}
