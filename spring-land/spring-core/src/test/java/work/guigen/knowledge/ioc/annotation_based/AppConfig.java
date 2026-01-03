package work.guigen.knowledge.ioc.annotation_based;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.support.PropertySourcesPlaceholderConfigurer;
import org.springframework.core.convert.ConversionService;
import org.springframework.format.support.DefaultFormattingConversionService;
import work.guigen.knowledge.ioc.annotation_based.mock.MyCustomConverter;

/**
 * <a href="https://docs.spring.io/spring-framework/reference/core/beans/annotation-config/value-annotations.html">...</a>
 */
@Configuration
@PropertySource("classpath:application.properties")
public class AppConfig {
    /**
     * When configuring a PropertySourcesPlaceholderConfigurer using JavaConfig, the @Bean method must be static.
     */
    @Bean
    public static PropertySourcesPlaceholderConfigurer propertyPlaceholderConfigurer() {
        return new PropertySourcesPlaceholderConfigurer();
    }

    @Bean
    public ConversionService conversionService() {
        DefaultFormattingConversionService conversionService = new DefaultFormattingConversionService();
        conversionService.addConverter(new MyCustomConverter());
        return conversionService;
    }

}