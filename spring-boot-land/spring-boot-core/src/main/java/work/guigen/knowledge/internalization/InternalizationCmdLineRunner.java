package work.guigen.knowledge.internalization;

import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Component;

import java.sql.SQLOutput;
import java.util.Locale;

@Component
public class InternalizationCmdLineRunner implements CommandLineRunner {
    @Autowired
    @Getter
    @Setter
    private MessageSource messageSource;

    @Override
    public void run(String... args) throws Exception {
        System.out.println(Locale.SIMPLIFIED_CHINESE.toString());
        System.out.println(Locale.US.toString());
        System.out.println(messageSource.getMessage("common.name", null, null));
        System.out.println(messageSource.getMessage("common.name", null, Locale.SIMPLIFIED_CHINESE));
        System.out.println(messageSource.getMessage("common.name", null, Locale.US));
    }

}
