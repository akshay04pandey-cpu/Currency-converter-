package com.weatherapp.weather.application.api;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;


public class Main {
    @JsonProperty("temp")
    private double temperature;
    private int humidity;

    public double getTemperature() {
        return temperature;
    }

    public int getHumidity() {
        return humidity;
    }
}
