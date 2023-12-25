package work.guigen.knowledge.snakeyaml.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "app.snakeyaml")
public class PersonProperties {
    private Long id;
    private String name;

}
