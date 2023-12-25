package work.guigen.knowledge.snakeyaml;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.config.YamlMapFactoryBean;
import org.springframework.core.io.ByteArrayResource;
import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.TypeDescription;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.constructor.Constructor;
import work.guigen.knowledge.snakeyaml.mock.CodeGenerate;
import work.guigen.knowledge.snakeyaml.mock.Entity;
import work.guigen.knowledge.snakeyaml.mock.Util;

import java.util.List;
import java.util.Map;

public class SnakeYamlTest {
    @Test
    public void test() {
        String content = Util.getLocalResource("snakeyaml/code-generate.yaml");
        YamlMapFactoryBean factory = new YamlMapFactoryBean();
        factory.setResources(new ByteArrayResource(content.getBytes()));
        Map<String, Object> map = factory.getObject();
//        System.out.println(map);
        List<Map<String, Object>> list = (List<Map<String, Object>>) map.get("guigen.code-generate");
//        System.out.println(list);
        for (Map<String, Object> childMap : list) {
            for (Map.Entry<String, Object> entry : childMap.entrySet()) {
                System.out.println(entry.getKey());
                System.out.println(entry.getValue());
            }
        }
        Object o = map.get("guigen.code-generate");
        System.out.println(map);
    }

    @Test
    public void testLoad() {
        String key = "guigen.code-generate";
        Yaml yaml = new Yaml();
        String content = Util.getLocalResource("snakeyaml/test-load.yaml");
        Map<String, Object> map = yaml.load(content);
        System.out.println(map);
        if (map.containsKey(key)) {
            Object value = map.get(key);
            String codeGenerateContent = yaml.dump(Map.of("entityList", value));
            System.out.println(codeGenerateContent);
            Constructor constructor = new Constructor(CodeGenerate.class, new LoaderOptions());
            TypeDescription typeDescription = new TypeDescription(CodeGenerate.class);
            typeDescription.addPropertyParameters("entityList", Entity.class);
            constructor.addTypeDescription(typeDescription);
            Yaml yaml2 = new Yaml(constructor);
            CodeGenerate codeGenerate = yaml2.load(codeGenerateContent);
            System.out.println(codeGenerate);
        }
    }

}
