package com.sparks.Weather_App.controller;

import com.sparks.Weather_App.dto.Root;
import com.sparks.Weather_App.dto.WeatherForecast;
import com.sparks.Weather_App.service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/weather")
@CrossOrigin
public class Controller {

    @Autowired
    private WeatherService service;

    @GetMapping("/forecast")
    public WeatherForecast getWeatherForecast(@RequestParam String city , @RequestParam int days){

        return service.getWeatherForecast(city,days);
    }
}
