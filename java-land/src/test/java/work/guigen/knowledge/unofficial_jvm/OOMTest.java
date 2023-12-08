package work.guigen.knowledge.unofficial_jvm;

import java.util.Vector;

public class OOMTest {

    /**
     * main方法修改参数的时候要选择"Add VM Option"
     * -Xmx20m -Xms5m -XX:+HeapDumpOnOutOfMemoryError -XX:HeapDumpPath=./dp.dump
     *
     * -Xmx20m -Xms5m -XX:OnOutOfMemoryError=D:/home/workspaces/jetbrains/IdeaProjects/testland/java-land/src/test/resources/work/guigen/knowledge/jvm/hello.bat
     */
    public static void main(String[] args) {
        Vector<byte[]> v = new Vector<>();
        for (int i = 0; i < 25; i++) {
            v.add(new byte[1024 * 1024]);
        }
        System.out.println(v);
    }

}
