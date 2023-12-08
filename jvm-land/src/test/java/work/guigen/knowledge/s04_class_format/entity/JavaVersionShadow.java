package work.guigen.knowledge.s04_class_format.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JavaVersionShadow {
    private Integer major;
    private Integer minor;

}
