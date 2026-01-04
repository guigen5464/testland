package work.guigen.knowledge;

import org.springframework.boot.Banner;
import org.springframework.boot.ExitCodeGenerator;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
//@ConfigurationPropertiesScan({ "com.example.app", "com.example.another" })
public class MyApplication {

	public static void main(String[] args) {
		SpringApplication.run(MyApplication.class, args);
//		SpringApplication application = new SpringApplication(MyApplication.class);
//		application.setBannerMode(Banner.Mode.OFF);
//		application.run(args);

		/**
		 * Fluent Builder API
		 */
//		new SpringApplicationBuilder().sources(Parent.class)
//				.child(Application.class)
//				.bannerMode(Banner.Mode.OFF)
//				.run(args);
	}

//	/**
//	 * Application Exit
//	 */
//	public static void main(String[] args) {
//		System.exit(SpringApplication.exit(SpringApplication.run(MyApplication.class, args)));
//	}
//
//	@Bean
//	public ExitCodeGenerator exitCodeGenerator() {
//		return () -> 42;
//	}

}