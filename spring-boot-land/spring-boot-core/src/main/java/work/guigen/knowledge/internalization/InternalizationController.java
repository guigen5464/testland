package work.guigen.knowledge.internalization;

import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InternalizationController {
    @Autowired
    @Getter
    @Setter
    private MessageSource messageSource;

    @GetMapping("/api/i18n/zh")
    public String getName() {
        String name = messageSource.getMessage("common.name", null, null);
        System.out.println(name);
        return name;
    }

}
