package work.guigen.knowledge.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StartPointController {

    @GetMapping("/api/sp")
    public Object sp() {
        return "Start Point";
    }

}
