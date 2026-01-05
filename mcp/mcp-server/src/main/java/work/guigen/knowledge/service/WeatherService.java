package work.guigen.knowledge.service;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.io.UnsupportedEncodingException;

@Service
public class WeatherService {

    @Tool(description = "获取城市的温度")
    public String getWeather(String city) throws UnsupportedEncodingException {
        return city + "的温度是" + city.length();
    }

}