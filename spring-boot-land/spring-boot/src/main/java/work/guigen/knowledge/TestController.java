package work.guigen.knowledge;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class TestController {
    @GetMapping("/api/get")
    public Object get() {
        return List.of("1", "2", "3");
//        return List.of("1", "2", "3", "4");
    }

}
