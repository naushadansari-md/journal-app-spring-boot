package org.luv2code.service;

import org.luv2code.api.response.WeatherResponse;
import org.luv2code.cache.AppCache;
import org.luv2code.constant.PlaceHolder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WeatherService {

    @Value("${weather.api.key}")
    //@Value("${weather_api_key}")
    private String apiKey;

    @Autowired
    private AppCache appCache;

    @Autowired
    private RestTemplate restTemplate;
    // Rest template is a spring class which is used to process http request and gives the response to user.

    public WeatherResponse getWeather(String city) {
        String finalAPI = appCache.app_Cache.get(AppCache.keys.WEATHER_API.toString())
                .replace(PlaceHolder.API_KEY, apiKey)
                .replace(PlaceHolder.CITY, city);

        ResponseEntity<WeatherResponse> responseEntity = restTemplate.exchange(finalAPI, HttpMethod.GET, null, WeatherResponse.class);
        WeatherResponse weatherResponse = responseEntity.getBody();
        return weatherResponse;

    }


}
