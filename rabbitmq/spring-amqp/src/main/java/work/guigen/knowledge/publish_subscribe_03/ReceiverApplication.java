package work.guigen.knowledge.publish_subscribe_03;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class ReceiverApplication {

    public static void main(String[] args) {
        SpringApplication application = new SpringApplication(ReceiverApplication.class);
        application.setAdditionalProfiles("tut3", "pub-sub", "publish-subscribe", "receiver");
        application.run(args);
    }

}
