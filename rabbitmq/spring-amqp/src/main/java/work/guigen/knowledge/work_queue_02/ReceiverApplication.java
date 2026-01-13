package work.guigen.knowledge.work_queue_02;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class ReceiverApplication {

    public static void main(String[] args) {
        SpringApplication application = new SpringApplication(ReceiverApplication.class);
        application.setAdditionalProfiles("tut2", "work-queues", "receiver");
        application.run(args);
    }

}
