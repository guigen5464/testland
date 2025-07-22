package work.guigen.knowledge.service.impl;

import lombok.Getter;
import org.springframework.stereotype.Service;
import work.guigen.knowledge.dao.ExampleAbcDao;
import work.guigen.knowledge.entity.ExampleAbc;
import work.guigen.knowledge.service.ExampleAbcService;

import java.util.List;

/**
 * 示例service
 *
 * @author guigen
 * @since 1.0.0
 */
@Service
public class ExampleAbcServiceImpl implements ExampleAbcService {
    @Getter
    private final ExampleAbcDao dao;

    public ExampleAbcServiceImpl(ExampleAbcDao dao) {
        this.dao = dao;
    }

    @Override
    public List<ExampleAbc> find(ExampleAbc e) {
        return dao.find(e);
    }

    @Override
    public void save(ExampleAbc e) {
        dao.save(e);
    }

}
