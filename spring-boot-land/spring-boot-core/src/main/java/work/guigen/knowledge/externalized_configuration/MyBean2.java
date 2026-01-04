package work.guigen.knowledge.externalized_configuration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class MyBean2 {

	@Value("${name}")
	private String name;

	// ...

}