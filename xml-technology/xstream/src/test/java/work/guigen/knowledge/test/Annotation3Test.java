package work.guigen.knowledge.test;

import com.thoughtworks.xstream.XStream;
import org.junit.jupiter.api.Test;
import work.guigen.knowledge.entity.RendezvousMessage2;
import work.guigen.knowledge.entity.RendezvousMessage3;

/**
 * 由于是在同一个entity上做的修改，所以只保留了一个test类，更多的去他们的官方地址看
 * <p>
 * https://x-stream.github.io/annotations-tutorial.html
 */
public class Annotation3Test {
    @Test
    public void test() {
        XStream xstream = new XStream();
//        xstream.processAnnotations(RendezvousMessage3.class);
        xstream.autodetectAnnotations(true);
        RendezvousMessage3 msg = new RendezvousMessage3(15, true, "This is the message content.");
        System.out.println(xstream.toXML(msg));
    }

}
