package work.guigen.knowledge.unofficial_jvm;

import lombok.SneakyThrows;
import work.guigen.knowledge.unofficial_jvm.mock.Address;
import work.guigen.knowledge.unofficial_jvm.mock.Fruit;
import work.guigen.knowledge.unofficial_jvm.mock.FruitColor;
import work.guigen.knowledge.unofficial_jvm.mock.People;

public class ProfilerTest {

    /**
     * 测试intellij的内存分析工具profiler
     * <pre>
     * 1. 找到程序对应的pid
     *      jps -m -l -v
     * 2. 根据pid生成hprof文件
     *      jmap -dump:format=b,file=d:\heap.hprof 15828
     * 3. 通过profiler打开hprof文件
     *      a. 左侧工具栏找到profiler
     *      （或者通过顶部工具栏View->Tool Windows->Profiler打开）
     *      b. 选中Open snapshot:jfr or hprof file代开hprof文件
     *
     * 注：
     * 1. 参考pics/profiler1，pics/profiler2
     * 2. jps、jmap为jdk自带工具
     * </pre>
     */
    @SneakyThrows
    public static void main(String[] args) {
        People p = People.builder()
                .id(3L)
                .name("人的名字")
                .phone("他的电话号码")
                .address(Address.builder()
                        .id(10L)
                        .location("长安省长安市长安县")
                        .build())
                .fruitLiked(Fruit.builder()
                        .id(5L)
                        .name("青苹果")
                        .color(FruitColor.GREEN)
                        .build())
                .build();
        int i = 0;
        while (i < 1000) {
            System.out.println("打印第" + i + "次:" + p);
            i++;
            Thread.sleep(3000);
        }
    }

}
