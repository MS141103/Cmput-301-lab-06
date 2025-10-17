package com.example.listycity;

import androidx.annotation.Nullable;

/**
 * Tgis is a class that defines a city
 */
public class City implements Comparable{
    private String city;
    private String province;


    City(String city, String province){
        this.city = city;
        this.province = province;
    }
    String getCityName(){
        return this.city;
    }
    String getProvinceName(){
        return this.province;
    }
    @Override
    public int compareTo(Object o) {
        City city = (City) o;
        return this.city.compareTo(city.getCityName()); // this.city refers to the city name
    }

    @Override
    public boolean equals(@Nullable Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass()) return false;
        City other = (City) o;
        //compare both city name and [province for equality
        if (this.city == null) {
            if (other.city != null) return false;

        } else if (!this.city.equals(other.city)) {
            return false;
        }
        if (this.province == null) {
            return other.province == null;
        } else {
            return this.province.equals(other.province);
        }
    }

    @Override
    public int hashCode() {
        int result = (city != null) ? city.hashCode() : 0;
        result = 31 * result + ((province != null) ? province.hashCode() : 0);
        return result;
    }
}
