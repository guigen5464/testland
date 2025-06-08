package work.guigen.knowledge.test;

import com.thoughtworks.xstream.XStream;
import org.junit.jupiter.api.Test;
import work.guigen.knowledge.entity.Author;
import work.guigen.knowledge.entity.Blog;
import work.guigen.knowledge.entity.Entry;

public class XStream4Test {
    @Test
    public void test() {

        Blog teamBlog = new Blog(new Author("Guilherme Silveira"));
        teamBlog.add(new Entry("first","My first blog entry."));
        teamBlog.add(new Entry("tutorial",
                "Today we have developed a nice alias tutorial. Tell your friends! NOW!"));

        XStream xstream = new XStream();
        xstream.alias("blog", Blog.class);
        xstream.alias("entry", Entry.class);

        xstream.addImplicitCollection(Blog.class, "entries");

        System.out.println(xstream.toXML(teamBlog));
    }

}
