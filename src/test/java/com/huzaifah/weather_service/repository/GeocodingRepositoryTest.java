package com.huzaifah.weather_service.repository;

import com.huzaifah.weather_service.model.CityCoordinates;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestClient;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.method;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withServerError;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

class GeocodingRepositoryTest {

    private static final String BASE_URL = "https://geocoding-api.open-meteo.com";
    private static final String MANCHESTER_URL = BASE_URL + "/v1/search?name=Manchester&count=10&countryCode=GB";

    private MockRestServiceServer server; //fake open-meteo
    private GeocodingRepository repository; //real repo

    @BeforeEach //runs before every test
    void setUp() {
        RestClient.Builder builder = RestClient.builder().baseUrl(BASE_URL);
        server = MockRestServiceServer.bindTo(builder).build(); //plug fake server into the restclient
        repository = new GeocodingRepository(builder.build()); //real repo using the fake server
    }

    @Test
    void returnsFirstResult_whenCityFound() {
        //fake api sends back two results
        String json = """
                {"results":[
                  {"name":"Manchester","latitude":53.48095,"longitude":-2.23743,"country_code":"GB"},
                  {"name":"Manchester Airport","latitude":53.35374,"longitude":-2.27495,"country_code":"GB"}
                ]}
                """;
        server.expect(requestTo(MANCHESTER_URL)) //checks the url is built right
                .andExpect(method(HttpMethod.GET))
                .andRespond(withSuccess(json, MediaType.APPLICATION_JSON));

        CityCoordinates result = repository.searchCity("Manchester");

        assertTrue(result.isFound());
        assertEquals("Manchester", result.getCityName()); //first result not the airport
        assertEquals(53.48095, result.getLatitude());
        assertEquals(-2.23743, result.getLongitude());
        server.verify(); //api was actually called
    }

    @Test
    void returnsNoCity_whenResultsMissing() {
        //what open-meteo sends for an unknown city, no results field
        server.expect(requestTo(MANCHESTER_URL))
                .andRespond(withSuccess("{\"generationtime_ms\":0.1}", MediaType.APPLICATION_JSON));

        CityCoordinates result = repository.searchCity("Manchester");

        assertFalse(result.isFound());
        server.verify();
    }

    @Test
    void returnsNoCity_whenResultsEmpty() {
        //results list there but empty
        server.expect(requestTo(MANCHESTER_URL))
                .andRespond(withSuccess("{\"results\":[]}", MediaType.APPLICATION_JSON));

        CityCoordinates result = repository.searchCity("Manchester");

        assertFalse(result.isFound());
        server.verify();
    }

    @Test
    void returnsNoCity_whenApiFails() {
        //fake api sends back a 500 error
        server.expect(requestTo(MANCHESTER_URL))
                .andRespond(withServerError());

        CityCoordinates result = repository.searchCity("Manchester");

        assertFalse(result.isFound()); //no crash, just no city
        server.verify();
    }
}