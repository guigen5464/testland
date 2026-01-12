package work.guigen.knowledge.hello_world_01;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class ReceiverApplication {

    public static void main(String[] args) {
        SpringApplication application = new SpringApplication(ReceiverApplication.class);
        application.setAdditionalProfiles("tut1", "hello-world", "receiver");
        application.run(args);
    }

}
