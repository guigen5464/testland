package work.guigen.knowledge.snakeyaml.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import work.guigen.knowledge.snakeyaml.properties.PersonProperties;

@RestController
public class PrintController {
    @Autowired
    private PersonProperties personProperties;

    @GetMapping("/api/snakeyaml/print")
    public Object print() {
        return personProperties;
    }

}
