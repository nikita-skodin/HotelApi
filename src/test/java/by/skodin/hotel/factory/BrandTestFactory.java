package by.skodin.hotel.factory;

import by.skodin.hotel.persistence.model.Brand;

public class BrandTestFactory {

    public static Brand createBrand(String name) {
        Brand brand = new Brand();
        brand.setName(name);
        return brand;
    }
}