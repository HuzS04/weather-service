package com.huzaifah.weather_service.service;

import com.huzaifah.weather_service.model.CityCoordinates;
import com.huzaifah.weather_service.model.NoCityCoordinates;
import com.huzaifah.weather_service.repository.GeocodingRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class) //turns on mockito for this test class
class GeocodingServiceTest {

    @Mock //fake repository
    private GeocodingRepository repository;

    @InjectMocks //real service with the fake repo inside
    private GeocodingService service;

    @Test
    void returnsCoordinates_whenCityFound() {
        //fake repo returns manchester
        CityCoordinates manchester = new CityCoordinates("Manchester", 53.48, -2.24);
        when(repository.searchCity("Manchester")).thenReturn(manchester);

        CityCoordinates result = service.resolveCoordinates("Manchester"); //call real method

        assertEquals(manchester, result); //should get back what repo gave
        verify(repository, times(1)).searchCity("Manchester"); //repo called once with manchester
    }

    @Test
    void returnsNoCityCoordinates_whenCityNotFound() {
        //fake repo returns no city
        when(repository.searchCity("Xyzabc")).thenReturn(new NoCityCoordinates("Xyzabc"));

        CityCoordinates result = service.resolveCoordinates("Xyzabc"); //call real method

        assertFalse(result.isFound()); //nothing found
        verify(repository, times(1)).searchCity("Xyzabc"); //repo called once with xyzabc
    }

    @Test
    void returnsNoCityCoordinates_whenNameBlank() {
        //blank name so it stops at the name check, no fake repo setup needed
        CityCoordinates result = service.resolveCoordinates(" "); //spaces only

        assertFalse(result.isFound()); //nothing found
        verify(repository, never()).searchCity(any()); //repo should never be called
    }
}