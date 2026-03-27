package com.weatherapp.weather.application.service;

import com.weatherapp.weather.application.api.WeatherApiResponse;
import com.weatherapp.weather.application.dto.WeatherResponseDto;
import com.weatherapp.weather.application.exception.CityNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

@Service

public class WeatherService {

    private static final Logger log =
            LoggerFactory.getLogger(WeatherService.class);

    public void test() {
        log.info("Service working");
    }


    @Value("${weather.api.key}")
    private String apikey;

    public WeatherResponseDto getWeatherByCity(String city) {
        try {



        log.info("Fetching weather for city: {}", city);
        String url = "https://api.openweathermap.org/data/2.5/weather?q="
                + city + "&appid=" + apikey + "&units=metric";
        RestTemplate restTemplate = new RestTemplate();
        WeatherApiResponse response = restTemplate.getForObject(url, WeatherApiResponse.class);

        return new WeatherResponseDto(response.getName(),
                response.getMain().getTemperature(),
                response.getMain().getHumidity(),
                response.getWeather().get(0).getDescription());
    }
        catch (HttpClientErrorException.NotFound ex)
        {
            log.warn("City Not Found: {}" , city);
            throw new CityNotFoundException("City Not Found!");
        }
    }
}
