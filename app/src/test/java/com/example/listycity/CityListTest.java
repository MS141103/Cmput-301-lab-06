package com.example.listycity;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class CityListTest {
    private CityList mockCityList() {
        CityList cityList = new CityList();
        cityList.add(mockCity());
        return cityList;
    }

    private City mockCity() {
        return new City("Edmonton", "Alberta");
    }

    @Test
    void testAdd() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.getCities().size());
        City city = new City("Regina", "Saskatchewan");
        cityList.add(city);
        assertEquals(2, cityList.getCities().size());
        assertTrue(cityList.getCities().contains(city));
    }

    @Test
    void testAddException() {
        CityList cityList = mockCityList();
        City city = new City("Yellowknife", "Northwest Territories");
        cityList.add(city);
        assertThrows(IllegalArgumentException.class, () -> {
            cityList.add(city);
        });
    }

    @Test
    void testGetCities() {
        CityList cityList = mockCityList();
// This line checks if the first city in the cityList (retrieved by cityList.getCities().get(0))
// is the same as the city returned by mockCity()
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(0)));
// This pushes down the original city
        City city = new City("Charlottetown", "Prince Edward Island");
        cityList.add(city);
// Now the original city should be at position 1
        assertEquals(0, city.compareTo(cityList.getCities().get(0)));
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(1)));
    }

    @Test
    void testHasCityPresent() {
        CityList cityList = mockCityList();
        assertTrue(cityList.hasCity(mockCity()), "hasCity should return true for a city that was added");
    }

    @Test
    void testHasCityAbsent() {
        CityList cityList = mockCityList();
        City city = new City("Vancouver", "British Columbia");
        assertFalse(cityList.hasCity(city), "hasCity should return false for a city that was not added");
    }

    @Test
    void testDeleteRemovesCity() {
        CityList cityList = mockCityList();
        City city = mockCity();
        // ensure present first
        assertTrue(cityList.hasCity(city));
        cityList.delete(city);
        // ensure removed
        assertFalse(cityList.hasCity(city));
        assertEquals(0, cityList.countCities(), "countCities should reflect removal");
    }

    @Test
    void testDeleteThrowsExceptionWhenNotPresent() {
        CityList cityList = mockCityList();
        City notInList = new City("Toronto", "Ontario");
        assertThrows(IllegalArgumentException.class, () -> {
            cityList.delete(notInList);
        }, "delete should throw IllegalArgumentException if city is not in the list");
    }

    @Test
    void testCountCities() {
        CityList cityList = new CityList();
        assertEquals(0, cityList.countCities(), "new list should start empty");
        cityList.add(new City("Halifax", "Nova Scotia"));
        cityList.add(new City("St. John's", "Newfoundland and Labrador"));
        assertEquals(2, cityList.countCities(), "countCities should reflect number of added cities");
    }

}
