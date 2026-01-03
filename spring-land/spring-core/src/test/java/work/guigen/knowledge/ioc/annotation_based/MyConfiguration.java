package work.guigen.knowledge.ioc.annotation_based;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import work.guigen.knowledge.ioc.annotation_based.mock.IntegerStore;
import work.guigen.knowledge.ioc.annotation_based.mock.StringStore;

@Configuration
public class MyConfiguration {

	@Bean
	public StringStore stringStore() {
		return new StringStore();
	}

	@Bean
	public IntegerStore integerStore() {
		return new IntegerStore();
	}
}