package work.guigen.knowledge.test.raw;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;

import java.io.IOException;

public class RawXmlSerializer2<T> extends JsonSerializer<T> {
    @Override
    public void serialize(T value, JsonGenerator gen, SerializerProvider provider) throws IOException {
        if (value instanceof RawXmlContent content) {
            gen.writeRawValue(content.getValue()); // 直接写入未转义的内容
        } else if (value instanceof RawXmlMap map) {
            gen.writeRawValue(map.getContent().getValue()); // 直接写入未转义的内容
        }
    }

}