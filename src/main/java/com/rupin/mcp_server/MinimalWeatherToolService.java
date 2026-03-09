package com.rupin.mcp_server;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Map;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;
import com.github.javafaker.Faker;

@Service
public class MinimalWeatherToolService {

    private final ObjectMapper objectMapper = new ObjectMapper();
    private final Faker faker = new Faker();

    @Tool(description = "Get minimal weather summary for a city")
    public String getMinimalWeather(
            @ToolParam(description = "City name") String city) {
        Weather weather = generateWeather();
        int temperatureC = weather.temperatureC();
        String condition = weather.condition();
        Map<String, Object> result = Map.of(
                "city", city,
                "temperatureC", temperatureC,
                "condition", condition,
                "summary", city + " is " + condition + " at "
                        + temperatureC + "°C");
        try {
            return objectMapper.writeValueAsString(result);
        } catch (JsonProcessingException e) {
            throw new IllegalStateException("Failed to serialize minimal weather response", e);
        }
    }

    static record Weather(int temperatureC, String condition) {
    }

    private Weather generateWeather() {
        int temperatureC = faker.number().numberBetween(-10, 35);
        String condition;
        if (temperatureC <= 0) {
            condition = faker.options().option("Snowy", "Cloudy");
        } else if (temperatureC <= 12) {
            condition = faker.options().option("Cloudy", "Rainy");
        } else if (temperatureC <= 24) {
            condition = faker.options().option("Sunny", "Cloudy", "Rainy");
        } else {
            condition = faker.options().option("Sunny", "Cloudy");
        }
        return new Weather(temperatureC, condition);
    }
}