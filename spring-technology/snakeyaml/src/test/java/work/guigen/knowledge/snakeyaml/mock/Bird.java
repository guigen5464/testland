package work.guigen.knowledge.snakeyaml.mock;

import lombok.Data;

@Data
public class Bird extends AbstractAnimal<Nest> {

    private Nest home;

    public Nest getHome() {
        return home;
    }

    public void setHome(Nest home) {
        this.home = home;
    }
}