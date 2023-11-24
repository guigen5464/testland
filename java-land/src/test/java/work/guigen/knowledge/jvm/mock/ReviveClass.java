package work.guigen.knowledge.jvm.mock;

public class ReviveClass {
    public static ReviveClass thisObj;

//    这个方法已经被标记移除
//    @Override
//    protected void finalize() throws Throwable {
//        super.finalize();
//    }

    @Override
    public String toString() {
        return "这个对象";
    }
}
