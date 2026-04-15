package by.skodin.hotel.controller;

import by.skodin.hotel.factory.AmenityTestFactory;
import by.skodin.hotel.factory.BrandTestFactory;
import by.skodin.hotel.factory.HotelTestFactory;
import by.skodin.hotel.persistence.model.Amenity;
import by.skodin.hotel.persistence.model.Brand;
import by.skodin.hotel.persistence.model.Hotel;
import by.skodin.hotel.persistence.repository.AmenityRepository;
import by.skodin.hotel.persistence.repository.BrandRepository;
import by.skodin.hotel.persistence.repository.HotelRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class HotelControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private HotelRepository hotelRepository;

    @Autowired
    private BrandRepository brandRepository;

    @Autowired
    private AmenityRepository amenityRepository;

    @BeforeEach
    void setup() {
        amenityRepository.deleteAll();
        hotelRepository.deleteAll();
        brandRepository.deleteAll();

        Brand hilton = brandRepository.save(BrandTestFactory.createBrand("Hilton"));

        Brand marriott = brandRepository.save(BrandTestFactory.createBrand("Marriott"));

        Amenity wifi = amenityRepository.save(AmenityTestFactory.createAmenity("Free WiFi"));

        Amenity pool = amenityRepository.save(AmenityTestFactory.createAmenity("Pool"));

        final var hotels = HotelTestFactory.createHotels(hilton, marriott, wifi, pool);
        hotelRepository.saveAll(hotels);
    }

    @Test
    void shouldReturnAllHotels() throws Exception {
        mockMvc.perform(get("/property-view/hotels"))
                .andExpect(status().isOk())

                .andExpect(jsonPath("$[0].name")
                        .value("DoubleTree by Hilton Minsk"))

                .andExpect(jsonPath("$[0].phone")
                        .value("+375 17 309-80-00"))

                .andExpect(jsonPath("$[0].address")
                        .value("9 Pobediteley Avenue, Minsk, 220004, Belarus"));
    }

    @Test
    void shouldReturnHotelById() throws Exception {
        Hotel hotel = hotelRepository.findAll().get(0);
        Long id = hotel.getId();

        mockMvc.perform(get("/property-view/hotels/{id}", id))
                .andExpect(status().isOk())

                .andExpect(jsonPath("$.id").value(id))
                .andExpect(jsonPath("$.name")
                        .value("DoubleTree by Hilton Minsk"))
                .andExpect(jsonPath("$.description")
                        .value("Test description"))

                .andExpect(jsonPath("$.brand")
                        .value("Hilton"))

                .andExpect(jsonPath("$.address.city").value("Minsk"))
                .andExpect(jsonPath("$.address.street")
                        .value("Pobediteley Avenue"))

                .andExpect(jsonPath("$.contacts.phone")
                        .value("+375 17 309-80-00"))

                .andExpect(jsonPath("$.amenities").isArray())
                .andExpect(jsonPath("$.amenities")
                        .value(org.hamcrest.Matchers.hasItems(
                                "Free WiFi"
                        )));
    }

    @Test
    void shouldReturn404WhenHotelNotFound() throws Exception {
        mockMvc.perform(get("/property-view/hotels/{id}", 999L)).andExpect(status().isNotFound());
    }

    @Test
    void shouldCreateHotel() throws Exception {
        String requestJson = """
                {
                  "name": "DoubleTree by Hilton Minsk",
                  "description": "Test description",
                  "brand": "Hilton",
                  "address": {
                    "houseNumber": 9,
                    "street": "Pobediteley Avenue",
                    "city": "Minsk",
                    "country": "Belarus",
                    "postCode": "220004"
                  },
                  "contacts": {
                    "phone": "+375 17 309-80-00",
                    "email": "test@mail.com"
                  },
                  "arrivalTime": {
                    "checkIn": "14:00",
                    "checkOut": "12:00"
                  }
                }
                """;

        mockMvc.perform(post("/property-view/hotels")
                        .contentType("application/json")
                        .content(requestJson))
                .andExpect(status().isOk())

                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.name")
                        .value("DoubleTree by Hilton Minsk"))
                .andExpect(jsonPath("$.phone")
                        .value("+375 17 309-80-00"))

                .andExpect(jsonPath("$.address")
                        .value("9 Pobediteley Avenue, Minsk, 220004, Belarus"));

        List<Hotel> hotels = hotelRepository.findAll();

        Hotel saved = hotels.get(3);

        assertEquals("DoubleTree by Hilton Minsk", saved.getName());
        assertEquals("Hilton", saved.getBrand().getName());
        assertEquals("Minsk", saved.getAddress().getCity());
    }

    @Test
    void shouldAddAmenitiesToHotel() throws Exception {
        Hotel hotel = hotelRepository.findAll().get(0);
        Long id = hotel.getId();
        String requestJson = """        
                ["Spa","Pool"]
                """;
        mockMvc.perform(post("/property-view/hotels/{id}/amenities", id).contentType("application/json").content(requestJson)).andExpect(status().isOk());
        Hotel updated = hotelRepository.findById(id).orElseThrow();
        assertEquals(3, updated.getAmenities().size());
        var names = updated.getAmenities().stream().map(ha -> ha.getAmenity().getName()).toList();
        org.assertj.core.api.Assertions.assertThat(names).contains("Free WiFi", "Spa", "Pool");
    }

    @Test
    void shouldCreateAmenitiesIfNotExist() throws Exception {
        Hotel hotel = hotelRepository.findAll().get(0);
        Long id = hotel.getId();

        mockMvc.perform(post("/property-view/hotels/{id}/amenities", id)
                        .contentType("application/json")
                        .content("""
                                    ["Gym"]
                                """))
                .andExpect(status().isOk());

        List<Amenity> amenities = amenityRepository.findAll();

        assertEquals(3, amenities.size());
    }

    @Test
    void shouldNotDuplicateAmenities() throws Exception {
        Hotel hotel = hotelRepository.findAll().get(0);
        Long id = hotel.getId();

        String requestJson = """
                [
                  "Free WiFi",
                  "Free WiFi"
                ]
                """;

        mockMvc.perform(post("/property-view/hotels/{id}/amenities", id)
                        .contentType("application/json")
                        .content(requestJson))
                .andExpect(status().isOk());

        Hotel updated = hotelRepository.findById(id).orElseThrow();

        long wifiCount = updated.getAmenities().stream()
                .filter(a -> a.getAmenity().getName().equals("Free WiFi"))
                .count();

        assertEquals(1, wifiCount);
    }

    @Test
    void shouldSearchByCity() throws Exception {
        mockMvc.perform(get("/property-view/search")
                        .param("city", "Minsk"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test
    void shouldSearchByBrand() throws Exception {
        mockMvc.perform(get("/property-view/search")
                        .param("brand", "Hilton"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test
    void shouldSearchByAmenities() throws Exception {
        mockMvc.perform(get("/property-view/search")
                        .param("amenities", "Pool"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test
    void shouldSearchByCityAndAmenity() throws Exception {
        mockMvc.perform(get("/property-view/search")
                        .param("city", "Minsk")
                        .param("amenities", "Pool"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].name")
                        .value("Marriott Minsk"));
    }

    @Test
    void shouldSearchCaseInsensitive() throws Exception {
        mockMvc.perform(get("/property-view/search")
                        .param("city", "minsk"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test
    void shouldReturnHistogramByCity() throws Exception {
        mockMvc.perform(get("/property-view/histogram/city"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.Minsk").value(2))
                .andExpect(jsonPath("$.Warsaw").value(1));
    }

    @Test
    void shouldReturnHistogramByBrand() throws Exception {
        mockMvc.perform(get("/property-view/histogram/brand"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.Hilton").value(2))
                .andExpect(jsonPath("$.Marriott").value(1));
    }

    @Test
    void shouldReturnHistogramByCountry() throws Exception {
        mockMvc.perform(get("/property-view/histogram/country"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.Belarus").value(2))
                .andExpect(jsonPath("$.Poland").value(1));
    }

    @Test
    void shouldReturnHistogramCaseInsensitiveParam() throws Exception {
        mockMvc.perform(get("/property-view/histogram/CITY"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.Minsk").value(2));
    }

    @Test
    void shouldReturnBadRequestForUnknownHistogramParam() throws Exception {
        mockMvc.perform(get("/property-view/histogram/invalid"))
                .andExpect(status().isBadRequest());
    }

}