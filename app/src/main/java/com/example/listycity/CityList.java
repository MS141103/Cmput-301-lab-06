package com.example.listycity;


import com.example.listycity.City;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This is a class that keeps a list of city objects
 */
public class CityList {

    private List<City> cities = new ArrayList<>();

    /**
     * This adds a city to the list if the city does not exist
     *
     * @param city This is a candidate city to add
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * This returns a sorted list of cities
     *
     * @return Return the sorted list
     */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }

    /**
     * Return whether the given city is in the list.
     * Uses City.equals(...) to compare.
     *
     * @param city the city to check
     * @return true if present, false otherwise
     */
    public boolean hasCity(City city) {
        return cities.contains(city);
    }

    /**
     * Removes the given city from the list if present.
     * If the city does not exist, throws IllegalArgumentException.
     *
     * @param city the city to remove
     * @throws IllegalArgumentException when the city is not present
     */
    public void delete(City city) {
        if (!hasCity(city)) {
            throw new IllegalArgumentException("City not found in list");
        }
        cities.remove(city);
    }

    /**
     * Return how many cities are in the list.
     *
     * @return number of cities
     */
    public int countCities() {
        return cities.size();
    }
}
