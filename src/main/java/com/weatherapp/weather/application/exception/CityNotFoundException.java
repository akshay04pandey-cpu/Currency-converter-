package com.weatherapp.weather.application.exception;

public class CityNotFoundException extends RuntimeException {
    public CityNotFoundException(String message)
    {
        super(message);
    }
}
