package work.guigen.knowledge.externalized_configuration;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import work.guigen.knowledge.externalized_configuration.mock.MyPojo;

import java.util.ArrayList;
import java.util.List;

@Configuration
@ConfigurationProperties("my")
public class MyProperties2 {

	private final List<MyPojo> list = new ArrayList<>();

	public List<MyPojo> getList() {
		return this.list;
	}

}