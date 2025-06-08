package work.guigen.knowledge.entity;

import lombok.Data;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Data
public class Blog {
    private Author writer;
    private List<Entry> entries = new ArrayList<>();

    public Blog(Author writer) {
        this.writer = writer;
    }

    public void add(Entry entry) {
        entries.add(entry);
    }

    public List<Entry> getContent() {
        return entries;
    }

}