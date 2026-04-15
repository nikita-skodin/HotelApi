package by.skodin.hotel.factory;

import by.skodin.hotel.persistence.model.Amenity;
import by.skodin.hotel.persistence.model.Brand;
import by.skodin.hotel.persistence.model.Hotel;
import by.skodin.hotel.persistence.model.embedded.Address;
import by.skodin.hotel.persistence.model.embedded.Contacts;

import java.util.List;

public class HotelTestFactory {

    public static List<Hotel> createHotels(final Brand hilton, final Brand marriott, final Amenity wifi, final Amenity pool) {
        Hotel h1 = HotelTestFactory.createHotel(hilton);
        h1.getAddress().setCity("Minsk");
        h1.getAddress().setCountry("Belarus");
        h1.addAmenity(wifi);

        Hotel h2 = HotelTestFactory.createHotel(marriott);
        h2.setName("Marriott Minsk");
        h2.getAddress().setCity("Minsk");
        h2.getAddress().setCountry("Belarus");
        h2.addAmenity(pool);

        Hotel h3 = HotelTestFactory.createHotel(hilton);
        h3.setName("Hilton Warsaw");
        h3.getAddress().setCity("Warsaw");
        h3.getAddress().setCountry("Poland");
        h3.addAmenity(wifi);
        h3.addAmenity(pool);

        return List.of(h1, h2, h3);
    }

    public static Hotel createHotel(Brand brand) {
        Hotel hotel = new Hotel();
        hotel.setName("DoubleTree by Hilton Minsk");
        hotel.setDescription("Test description");
        hotel.setBrand(brand);

        Address address = new Address();
        address.setHouseNumber(9);
        address.setStreet("Pobediteley Avenue");
        address.setCity("Minsk");
        address.setCountry("Belarus");
        address.setPostCode("220004");

        Contacts contacts = new Contacts();
        contacts.setPhone("+375 17 309-80-00");
        contacts.setEmail("test@mail.com");

        hotel.setAddress(address);
        hotel.setContacts(contacts);

        return hotel;
    }
}