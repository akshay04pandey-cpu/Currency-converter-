package com.weatherapp.weather.application.controller;

import com.weatherapp.weather.application.dto.WeatherResponseDto;
import com.weatherapp.weather.application.service.WeatherService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/weather")
public class WeatherController {
    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }
    @GetMapping
   public WeatherResponseDto getWeather(@RequestParam String city) {
        return weatherService.getWeatherByCity(city);

    }}

