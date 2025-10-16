package com.example.listycitylab6;

/**
 * This is a class that defines a City.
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
    /**
     * The compareTo method compares the current city's name (this.city) with the name
     * of the other city (city.getCityName()). The city objects can be sorted according to the city names.
     * If two cities are equal then compareTo() method returns 0.
     */
    public int compareTo(Object o) {
        City city = (City) o;
        return this.city.compareTo(city.getCityName()); // this.city refers to the city name
    }
}