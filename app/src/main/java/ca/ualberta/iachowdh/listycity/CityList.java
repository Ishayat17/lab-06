package ca.ualberta.iachowdh.listycity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 *  This class holds the city type objects in a list
 */
public class CityList {
    private List<City> cities = new ArrayList<>();

    /**
     * This method add a city object to the cities list
     * @param city
     *  This is a City object we want to add to the list
     * @throws  IllegalArgumentException if the city already exists
     */
    public void add(City city) {
        if(cities.contains(city))
            throw new IllegalArgumentException();
        cities.add(city);
    }

    /**
     * This method sorts the list of cities
     * @return
     *      a sorted list
     */

    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }
}
