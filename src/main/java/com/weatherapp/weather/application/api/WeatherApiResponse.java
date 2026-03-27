package com.weatherapp.weather.application.api;

import lombok.Data;

import java.util.List;


public class WeatherApiResponse {
    private String name;
    private Main main;
    private List<Weather> weather;

    public String getName() {
        return name;
    }

    public Main getMain() {
        return main;
    }

    public List<Weather> getWeather() {
        return weather;
    }
}
