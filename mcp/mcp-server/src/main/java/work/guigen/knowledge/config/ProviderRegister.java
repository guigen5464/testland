package work.guigen.knowledge.config;

import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import work.guigen.knowledge.service.WeatherService;

@Configuration
public class ProviderRegister {

    @Bean
    public ToolCallbackProvider weatherTools(WeatherService weatherService) {
        return MethodToolCallbackProvider.builder().toolObjects(weatherService).build();
    }

//    @Bean
//    public List<ToolCallback> tools(WeatherService weatherService) {
//        return List.of(ToolCallbacks.from(WeatherService.class));
//    }

}
