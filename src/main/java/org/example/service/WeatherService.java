package org.example.service;

import jakarta.inject.Singleton;
import org.example.client.WeatherClient;
import org.example.model.WeatherDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Map;

@Singleton
public class WeatherService {
    private static Logger logger = LoggerFactory.getLogger(WeatherService.class);
   private final WeatherClient weatherClient;

    public WeatherService(WeatherClient weatherClient) {
        this.weatherClient = weatherClient;
    }

    public WeatherDto getWeather(String city) {
        Map response = weatherClient.fetchWeather(city);
        Map location = (Map) response.get("location");
        Map current = (Map) response.get("current");
        logger.info("Full response {}", response);
        String cityName = (String) location.get("name");
        double temperature = ((Number) current.get("temperature")).doubleValue();
        int humidity = ((Number) current.get("humidity")).intValue();
        double windSpeed = ((Number) current.get("wind_speed")).doubleValue();
        //"weather_descriptions" is a List in Weatherstack
        List<String> descriptions = (List<String>) current.get("weather_descriptions");
        String description = descriptions.get(0);
        logger.info("Description {}", description);
        //build and return the clean DTO
        return new WeatherDto(cityName, temperature, humidity, windSpeed, description);
    }
}
