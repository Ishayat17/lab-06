package ca.ualberta.iachowdh.listycity;

public class City implements  Comparable<City> {
    private String city;
    private String province;

public String getCity(){
    return this.city;
}
public String getProvince() {
    return this.province;
}
    City(String city, String province) {
        this.city = city;
        this.province = province;
    }
    @Override
    public int compareTo(City o){
        // City city = (City) o;
        return this.city.compareTo(o.getCity());
    }
}
