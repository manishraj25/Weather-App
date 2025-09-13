package com.sparks.Weather_App.service;

import com.sparks.Weather_App.dto.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
public class WeatherService {

    @Value("${weather.api.key}")
    private String apiKey;


    @Value("${weather.api.url}")
    private String apiUrl;

    RestTemplate template=new RestTemplate();


    public WeatherForecast getWeatherForecast(String city,int days){

        String Url=apiUrl+"?key="+apiKey+"&q="+city+"&days="+days;
        Root response=template.getForObject(Url, Root.class);
        WeatherForecast weatherForecast=new WeatherForecast();

        weatherForecast.setCity(response.location.getName());
        weatherForecast.setRegion(response.location.getRegion());
        weatherForecast.setCountry(response.location.getCountry());

        weatherForecast.setCondition(response.current.condition.getText());
        weatherForecast.setTemperature(response.current.getTemp_c());

        List<DayViseTemp> dayViseTempList=new ArrayList<>();
        ArrayList<Forecastday> forecast=response.forecast.getForecastday();
        for(Forecastday fd:forecast){
            DayViseTemp d=new DayViseTemp();
            d.setDate(fd.getDate());
            d.setMinTemp(fd.day.getMintemp_c());
            d.setAvgTemp(fd.day.getAvgtemp_c());
            d.setMaxTemp(fd.day.getMaxtemp_c());
            dayViseTempList.add(d);
        }
        weatherForecast.setDayViseTemps(dayViseTempList);

        return weatherForecast;
    }
}
