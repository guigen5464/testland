package work.guigen.knowledge.snakeyaml;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.config.YamlMapFactoryBean;
import org.springframework.core.io.ByteArrayResource;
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
    }

}
