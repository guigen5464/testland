package work.guigen.knowledge;

import com.baomidou.mybatisplus.test.autoconfigure.MybatisPlusTest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import work.guigen.knowledge.mock.Sample;
import work.guigen.knowledge.mapper.SampleMapper;

import static org.assertj.core.api.Assertions.assertThat;

@MybatisPlusTest
class MybatisPlusSampleTest {

    @Autowired
    private SampleMapper sampleMapper;

    @Test
    void testInsert() {
        Sample sample = new Sample();
        sample.setName("John");
        sampleMapper.insert(sample);
        assertThat(sample.getId()).isNotNull();
        System.out.println(sample.getId());
    }
}