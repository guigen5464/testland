package work.guigen.knowledge.ioc.classpath_scanning;

import org.springframework.stereotype.Component;

import java.lang.annotation.*;

/**
 * <a href="https://docs.spring.io/spring-framework/reference/core/beans/classpath-scanning.html">...</a>
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Component
public @interface Service {

	// ...
}