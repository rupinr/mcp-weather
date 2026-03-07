package com.rupin.mcp_server;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Map;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

@Service
public class MinimalWeatherToolService {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Tool(description = "Get minimal weather summary for a city")
    public String getMinimalWeather(
            @ToolParam(description = "City name") String city,
            @ToolParam(description = "Temperature in Celsius") double temperatureC,
            @ToolParam(description = "Simple condition like Sunny/Cloudy/Rain") String condition) {
        Map<String, Object> result = Map.of(
                "city", city,
                "temperatureC", temperatureC,
                "condition", condition,
                "summary", city + " is " + condition + " at " + temperatureC + "°C");
        try {
            return objectMapper.writeValueAsString(result);
        } catch (JsonProcessingException e) {
            throw new IllegalStateException("Failed to serialize minimal weather response", e);
        }
    }
}