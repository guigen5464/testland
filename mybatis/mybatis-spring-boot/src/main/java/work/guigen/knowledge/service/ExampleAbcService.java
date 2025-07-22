package work.guigen.knowledge.service;

import work.guigen.knowledge.entity.ExampleAbc;

import java.util.List;

/**
 * 示例service
 *
 * @author guigen
 * @since 1.0.0
 */
public interface ExampleAbcService {

    List<ExampleAbc> find(ExampleAbc e);

    void save(ExampleAbc e);

}
