package org.example.controller;

import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.annotation.QueryValue;
import io.micronaut.scheduling.TaskExecutors;
import io.micronaut.scheduling.annotation.ExecuteOn;
import org.example.model.WeatherDto;
import org.example.service.WeatherService;

@Controller("/api")
/*
    @ExecuteOn(TaskExecutors.BLOCKING) tells Micronaut to run this controller
   on a separate background thread instead of the main Netty event loop thread
   */

@ExecuteOn(TaskExecutors.BLOCKING)
public class WeatherController {
    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }
    @Get("/weather")
    public HttpResponse<WeatherDto> fetchWeather(@QueryValue String city){
        WeatherDto weather=weatherService.getWeather(city);
        return HttpResponse.ok(weather);
    }
}
