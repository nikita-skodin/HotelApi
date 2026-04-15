package by.skodin.hotel.persistence.specification;

import by.skodin.hotel.persistence.model.Amenity;
import by.skodin.hotel.persistence.model.Brand;
import by.skodin.hotel.persistence.model.Hotel;
import by.skodin.hotel.persistence.model.HotelAmenity;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class HotelSpecification {

    public static Specification<Hotel> byParams(
            String name,
            String brand,
            String city,
            String country,
            List<String> amenities
    ) {
        return (root, query, cb) -> {
            query.distinct(true);

            List<Predicate> predicates = new ArrayList<>();

            addNamePredicate(predicates, root, cb, name);
            addBrandPredicate(predicates, root, cb, brand);
            addCityPredicate(predicates, root, cb, city);
            addCountryPredicate(predicates, root, cb, country);
            addAmenitiesPredicate(predicates, root, cb, amenities);

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }

    private static void addNamePredicate(
            List<Predicate> predicates,
            Root<Hotel> root,
            CriteriaBuilder cb,
            String name
    ) {
        if (isBlank(name)) return;

        predicates.add(cb.like(
                cb.lower(root.get("name")),
                wrapWithWildcards(name.toLowerCase())
        ));
    }

    private static void addBrandPredicate(
            List<Predicate> predicates,
            Root<Hotel> root,
            CriteriaBuilder cb,
            String brand
    ) {
        if (isBlank(brand)) return;

        Join<Hotel, Brand> brandJoin = root.join("brand");
        predicates.add(cb.equal(
                cb.lower(brandJoin.get("name")),
                brand.toLowerCase()
        ));
    }

    private static void addCityPredicate(
            List<Predicate> predicates,
            Root<Hotel> root,
            CriteriaBuilder cb,
            String city
    ) {
        if (isBlank(city)) return;

        predicates.add(cb.equal(
                cb.lower(root.get("address").get("city")),
                city.toLowerCase()
        ));
    }

    private static void addCountryPredicate(
            List<Predicate> predicates,
            Root<Hotel> root,
            CriteriaBuilder cb,
            String country
    ) {
        if (isBlank(country)) return;

        predicates.add(cb.equal(
                cb.lower(root.get("address").get("country")),
                country.toLowerCase()
        ));
    }

    private static void addAmenitiesPredicate(
            List<Predicate> predicates,
            Root<Hotel> root,
            CriteriaBuilder cb,
            List<String> amenities
    ) {
        if (amenities == null || amenities.isEmpty()) return;

        Join<Hotel, HotelAmenity> hotelAmenityJoin = root.join("amenities");
        Join<HotelAmenity, Amenity> amenityJoin = hotelAmenityJoin.join("amenity");

        List<String> lowerAmenities = amenities.stream()
                .filter(Objects::nonNull)
                .map(String::toLowerCase)
                .toList();

        predicates.add(
                cb.lower(amenityJoin.get("name")).in(lowerAmenities)
        );
    }

    private static boolean isBlank(String str) {
        return str == null || str.isBlank();
    }

    private static String wrapWithWildcards(String value) {
        return "%" + value + "%";
    }
}