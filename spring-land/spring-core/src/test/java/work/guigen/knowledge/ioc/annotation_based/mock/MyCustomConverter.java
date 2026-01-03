package work.guigen.knowledge.ioc.annotation_based.mock;

import org.springframework.core.convert.converter.Converter;

public class MyCustomConverter<S, T> implements Converter<S, T> {
    @Override
    public T convert(S source) {
        return null;
    }

}
