package work.guigen.knowledge.ioc.classpath_scanning;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "work.guigen.knowledge.ioc.classpath_scanning")
//@ComponentScan(basePackages = "org.example", scopedProxy = ScopedProxyMode.INTERFACES)
//@ComponentScan(basePackages = "org.example", scopeResolver = MyScopeResolver.class)
//@ComponentScan(basePackages = "org.example", nameGenerator = MyNameGenerator.class)
//@ComponentScan("${app.scan.packages}")
public class AppConfig {
    // ...
}

