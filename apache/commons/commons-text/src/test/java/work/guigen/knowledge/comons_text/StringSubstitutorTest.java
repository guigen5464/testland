package work.guigen.knowledge.comons_text;

import org.apache.commons.text.StringSubstitutor;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

/**
 * <a href="https://commons.apache.org/proper/commons-text/apidocs/org/apache/commons/text/StringSubstitutor.html">...</a>
 */
public class StringSubstitutorTest {
    /**
     * Using System Properties
     */
    @Test
    public void testSimple() {
        System.out.println(StringSubstitutor
                .replaceSystemProperties("You are running with java.version = ${java.version} and os.name = ${os.name}."));
    }

    /**
     * Using a Custom Map
     */
    @Test
    public void testMap() {
        // Build map
        Map<String, String> valuesMap = new HashMap<>();
        valuesMap.put("animal", "quick brown fox");
        valuesMap.put("target", "lazy dog");
        String templateString = "The ${animal} jumped over the ${target}.";

        // Build StringSubstitutor
        StringSubstitutor sub = new StringSubstitutor(valuesMap);

        // Replace
        String resolvedString = sub.replace(templateString);
        System.out.println(resolvedString);
    }

    /**
     * Providing Default Values
     */
    @Test
    public void testDefaultValue() {
        // Build map
        Map<String, String> valuesMap = new HashMap<>();
        valuesMap.put("animal", "quick brown fox");
        valuesMap.put("target", "lazy dog");
        String templateString = "The ${animal} jumped over the ${target} ${undefined.number:-1234567890} times.";

        // Build StringSubstitutor
        StringSubstitutor sub = new StringSubstitutor(valuesMap);

        // Replace
        String resolvedString = sub.replace(templateString);
        System.out.println(resolvedString);
    }

    /**
     * Using Interpolation
     * 使用插值
     */
    @Test
    public void testInterpolation() {
        final StringSubstitutor interpolator = StringSubstitutor.createInterpolator();
        final String text = interpolator.replace(
                "Base64 Decoder:        ${base64Decoder:SGVsbG9Xb3JsZCE=}\n"
                        + "Base64 Encoder:        ${base64Encoder:HelloWorld!}\n"
                        + "Java Constant:         ${const:java.awt.event.KeyEvent.VK_ESCAPE}\n"
                        + "Date:                  ${date:yyyy-MM-dd}\n"
                        + "Environment Variable:  ${env:USERNAME}\n"
                        + "File Content:          ${file:UTF-8:src/test/resources/document.properties}\n"
                        + "Java:                  ${java:version}\n"
                        + "Localhost:             ${localhost:canonical-name}\n"
                        + "Properties File:       ${properties:src/test/resources/document.properties::mykey}\n"
                        + "Resource Bundle:       ${resourceBundle:org.apache.commons.text.example.testResourceBundleLookup:mykey}\n"
                        + "System Property:       ${sys:user.dir}\n"
                        + "URL Decoder:           ${urlDecoder:Hello%20World%21}\n"
                        + "URL Encoder:           ${urlEncoder:Hello World!}\n"
                        + "XML XPath:             ${xml:src/test/resources/document.xml:/root/path/to/node}\n");
        System.out.println(text);
    }

    /**
     * Using Recursive Variable Replacement
     */
    @Test
    public void testRecursive() {
        Map<String, String> valueMap = new HashMap<>(Map.of(
                "name", "John",
                "John", "测试2"
        ));
        StringSubstitutor sub = new StringSubstitutor(valueMap);
        sub.setEnableSubstitutionInVariables(true);

        System.out.println(sub.replace("The variable ${name} must be used."));
        System.out.println(sub.replace("The variable ${${name}} must be used."));

//        System.out.println(sub.replace(" ${jre-${java.specification.version}}"));

    }


}
