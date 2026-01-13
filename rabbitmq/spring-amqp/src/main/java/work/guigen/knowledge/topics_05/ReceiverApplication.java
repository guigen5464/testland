package work.guigen.knowledge.topics_05;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class ReceiverApplication {

    public static void main(String[] args) {
        SpringApplication application = new SpringApplication(ReceiverApplication.class);
        application.setAdditionalProfiles("tut5", "topics", "receiver");
        application.run(args);
    }

}
