package work.guigen.knowledge.logging;

import lombok.extern.java.Log;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Log
@Component
public class AppCmdLineRunner implements CommandLineRunner {

    @Override
    public void run(String... args) throws Exception {
        int i = 0;
        while (i <= 1000) {
//            log.info("12345678abcdefghaaaaaaaaaaaa   \t\t" + i);
            i++;
        }
    }

}
