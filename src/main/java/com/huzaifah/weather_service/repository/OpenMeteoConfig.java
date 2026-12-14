package com.huzaifah.weather_service.repository;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

import java.time.Duration;

@Configuration //marks this class as setup
public class OpenMeteoConfig {

    @Bean //run this method at the startup and keep the RestClient it returns
    public RestClient geocodingRestClient(
            @Value("${open-meteo.geocoding.base-url}") String baseUrl) { //passes base URL from YAML into the method
        return RestClient.builder() //build RestClient with open-meteo address saved
                .baseUrl(baseUrl)
                .build();
    }

    @Bean
    public RestClient forecastRestClient(
            //builds the forecast restClient with base url and timeouts from YAML
            @Value("${open-meteo.forecast.base-url}") String baseUrl,
            @Value("${open-meteo.forecast.connect-timeout}") Duration connectTimeout,
            @Value("${open-meteo.forecast.read-timeout}") Duration readTimeout) {
        SimpleClientHttpRequestFactory requestFactory = new SimpleClientHttpRequestFactory(); //Used to set timeouts and then passed to builder
        requestFactory.setConnectTimeout(connectTimeout); //set connect and read timeouts
        requestFactory.setReadTimeout(readTimeout);
        return RestClient.builder() //build client with these parameters
                .baseUrl(baseUrl)
                .requestFactory(requestFactory)
                .build();
    }
}
