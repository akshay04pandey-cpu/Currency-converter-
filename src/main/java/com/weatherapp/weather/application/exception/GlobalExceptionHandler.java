package com.weatherapp.weather.application.exception;

import com.weatherapp.weather.application.dto.ErrorResponse;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.logging.Logger;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(CityNotFoundException.class)
   @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleCityNotFound(CityNotFoundException exception)
    {
        return  new ErrorResponse(LocalDateTime.now(),404, "NOT FOUND", exception.getMessage());
    }
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ErrorResponse handleGenericException(Exception ex) {

        return new ErrorResponse(
                LocalDateTime.now(),
                500,
                "Internal Server Error",
                "Something went wrong"
        );
}}
