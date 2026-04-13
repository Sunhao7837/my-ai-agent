package com.agent.modules.function.impl;
import com.agent.modules.function.annotation.Function;
import org.springframework.stereotype.Service;
@Service
public class WeatherFunction {
    @Function(name = "get_weather", desc = "获取天气")
    public String getWeather(String city) {
        return city+" 晴，20℃";
    }
}
