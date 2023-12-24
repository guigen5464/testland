package work.guigen.knowledge.snakeyaml.mock;

import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.constructor.AbstractConstruct;
import org.yaml.snakeyaml.constructor.Constructor;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.ScalarNode;
import org.yaml.snakeyaml.nodes.Tag;

public class DiceConstructor extends Constructor {

    public DiceConstructor() {
        super(new LoaderOptions());
        this.yamlConstructors.put(new Tag("!dice"), new ConstructDice());
    }

    private class ConstructDice extends AbstractConstruct {

        public Object construct(Node node) {
            String val = constructScalar((ScalarNode) node);
            int position = val.indexOf('d');
            Integer a = Integer.valueOf(val.substring(0, position));
            Integer b = Integer.valueOf(val.substring(position + 1));
            return new Dice(a, b);
        }
    }
}