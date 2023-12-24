package work.guigen.knowledge.snakeyaml;

import lombok.SneakyThrows;
import org.junit.jupiter.api.Test;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.TypeDescription;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.constructor.Constructor;
import org.yaml.snakeyaml.nodes.Tag;
import org.yaml.snakeyaml.representer.Representer;
import work.guigen.knowledge.snakeyaml.mock.Car;
import work.guigen.knowledge.snakeyaml.mock.MyCar;
import work.guigen.knowledge.snakeyaml.mock.MyWheel;
import work.guigen.knowledge.snakeyaml.mock.Wheel;

import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import static org.junit.jupiter.api.Assertions.*;

public class T02_TypeSafeCollectionsTest {
    @Test
    public void testTypeSafeCollections() {
        Constructor constructor = new Constructor(Car.class, new LoaderOptions());//Car.class is root
        TypeDescription carDescription = new TypeDescription(Car.class);
        carDescription.putListPropertyType("wheels", Wheel.class);
        constructor.addTypeDescription(carDescription);
        Yaml yaml = new Yaml(constructor);
        String pathname = "src/test/resources/snakeyaml/car.yaml";
        Car car = loadFile(yaml, pathname);
        System.out.println(car);
    }

    @SneakyThrows
    <T> T loadFile(Yaml yaml, String pathname) {
        InputStream input = new FileInputStream(pathname);
        return yaml.load(input);
//        yaml.loadAs(input);
    }

    /**
     * 注意，不能格式化这个yaml文件。car-no-root-class-map.yaml
     * ？和:要对齐。如果格式化后会对不齐，导致文件解析失败
     */
    @Test
    public void testTypeSafeMap() {
        Constructor constructor = new Constructor(MyCar.class, new LoaderOptions());
        TypeDescription carDescription = new TypeDescription(MyCar.class);
        carDescription.putMapPropertyType("wheels", MyWheel.class, Date.class);
        constructor.addTypeDescription(carDescription);
        Yaml yaml = new Yaml(constructor);
//        MyCar car = yaml.load(Util.getLocalResource("constructor/car-no-root-class-map.yaml"));
        MyCar car = loadFile(yaml, "src/test/resources/snakeyaml/car-no-root-class-map.yaml");
        assertEquals("00-FF-Q2", car.getPlate());
        Map<MyWheel, Date> wheels = car.getWheels();
        assertNotNull(wheels);
        assertEquals(5, wheels.size());
        for (MyWheel wheel : wheels.keySet()) {
            assertTrue(wheel.getId() > 0);
            Date date = wheels.get(wheel);
            long time = date.getTime();
            assertEquals(0, time % 10000);
        }
    }

    public void testTypeSafeList2() {
        Constructor constructor = new Constructor(Car.class, new LoaderOptions());
        TypeDescription carDescription = new TypeDescription(Car.class);
        carDescription.addPropertyParameters("wheels", Wheel.class);
        constructor.addTypeDescription(carDescription);
        Yaml yaml = new Yaml(constructor);
//        Car car = yaml.load(Util.getLocalResource("constructor/car-no-root-class.yaml"));
        Car car = loadFile(yaml, "src/test/resources/snakeyaml/car-no-root-class.yaml");
        assertEquals("12-XP-F4", car.getPlate());
        List<Wheel> wheels = car.getWheels();
        assertNotNull(wheels);
        assertEquals(5, wheels.size());
        for (Wheel wheel : wheels) {
            assertTrue(wheel.getId() > 0);
        }
    }

    public void testTypeSafeMap2() {
        Constructor constructor = new Constructor(MyCar.class, new LoaderOptions());
        TypeDescription carDescription = new TypeDescription(MyCar.class);
        carDescription.addPropertyParameters("wheels", MyWheel.class, Object.class);
        constructor.addTypeDescription(carDescription);
        Yaml yaml = new Yaml(constructor);
//        MyCar car = yaml.load(Util.getLocalResource("src/test/resources/snakeyaml/car-no-root-class-map.yaml"));
        MyCar car = loadFile(yaml, "src/test/resources/snakeyaml/car-no-root-class-map.yaml");
        assertEquals("00-FF-Q2", car.getPlate());
        Map<MyWheel, Date> wheels = car.getWheels();
        assertNotNull(wheels);
        assertEquals(5, wheels.size());
        for (MyWheel wheel : wheels.keySet()) {
            assertTrue(wheel.getId() > 0);
            Date date = wheels.get(wheel);
            long time = date.getTime();
            assertEquals(0, time % 10000);
        }
    }

    public void testWithGlobalTag() {
        Map<MyWheel, Date> wheels = new TreeMap<MyWheel, Date>();
        long time = 1248212168084L;
        for (int i = 1; i < 6; i++) {
            MyWheel mw = new MyWheel();
            mw.setId(i);
            mw.setBrand(mw.getBrand() + i);
            wheels.put(mw, new Date(time + i));
        }
        MyCar c = new MyCar();
        c.setPlate("00-FF-Q2");
        c.setWheels(wheels);
        Representer representer = new Representer(new DumperOptions());
        representer.addClassTag(MyWheel.class, Tag.MAP);
        Yaml yaml = new Yaml(representer);
        String output = yaml.dump(c);
//        assertEquals(Util.getLocalResource("javabeans/mycar-with-global-tag1.yaml"), output);
        // load
//        Yaml beanLoader = YamlCreator.allowClassPrefix("org.yaml.snakeyaml");
        Yaml beanLoader = new Yaml();
        MyCar car = beanLoader.loadAs(output, MyCar.class);
        assertNotNull(car);
        assertEquals("00-FF-Q2", car.getPlate());
        assertEquals(5, car.getWheels().size());
        for (Date d : car.getWheels().values()) {
            // give a day for any timezone
            assertTrue(d.before(new Date(time + 1000 * 60 * 60 * 24)));
            assertTrue(d.after(new Date(time)));
        }
        Object wheel = car.getWheels().keySet().iterator().next();
        assertTrue(wheel instanceof MyWheel);
        MyWheel w = (MyWheel) wheel;
        assertEquals(1, w.getId());
        assertEquals("Pirelli1", w.getBrand());
    }

}
