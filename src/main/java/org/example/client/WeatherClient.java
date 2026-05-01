package org.example.client;

import io.micronaut.context.annotation.Value;
import io.micronaut.http.HttpRequest;
import io.micronaut.http.client.HttpClient;
import io.micronaut.http.client.annotation.Client;
import jakarta.inject.Singleton;

import java.util.Map;

@Singleton
public class WeatherClient {
    private final HttpClient httpClient;
    private final String apiKey;

    public WeatherClient(@Client("http://api.weatherstack.com") HttpClient httpClient,
                         @Value("${weatherstack.api-key}") String apiKey) {
        this.httpClient = httpClient;
        this.apiKey = apiKey;
    }

    public Map fetchWeather(String city) {
        String url = "http://api.weatherstack.com/current?access_key=" + apiKey + "&query=" + city;
        HttpRequest<?> request = HttpRequest.GET(url);
        return httpClient.toBlocking().retrieve(request, Map.class);
    }

}
