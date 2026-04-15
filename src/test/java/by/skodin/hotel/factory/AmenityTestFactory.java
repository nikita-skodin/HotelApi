package by.skodin.hotel.factory;

import by.skodin.hotel.persistence.model.Amenity;

public class AmenityTestFactory {

    public static Amenity createAmenity(String name) {
        Amenity amenity = new Amenity();
        amenity.setName(name);
        return amenity;
    }
}