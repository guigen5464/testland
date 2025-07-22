package work.guigen.knowledge.test.raw;

import com.fasterxml.jackson.annotation.JsonRawValue;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class RawXmlMap {
    private RawXmlContent content;
    private String id = "find";
    private String resultMap = "userMap";

    public RawXmlMap(RawXmlContent content) {
        this.content = content;
    }

}
