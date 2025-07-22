package work.guigen.knowledge.dao;

import org.apache.ibatis.annotations.Param;
import work.guigen.knowledge.entity.ExampleAbc;

import java.util.List;

/**
 * 示例dao
 *
 * @author guigen
 * @since 1.0.0
 */
public interface ExampleAbcDao {

    List<ExampleAbc> find(@Param("e") ExampleAbc e);

    void save(@Param("e") ExampleAbc e);

}
