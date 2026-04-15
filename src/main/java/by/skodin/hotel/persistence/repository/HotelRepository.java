package by.skodin.hotel.persistence.repository;

import by.skodin.hotel.persistence.model.Hotel;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface HotelRepository extends JpaRepository<Hotel, Long>, JpaSpecificationExecutor<Hotel> {

    @EntityGraph(attributePaths = {
            "brand",
            "amenities",
            "amenities.amenity"
    })
    Optional<Hotel> findById(Long id);

    @EntityGraph(attributePaths = {
            "brand"
    })
    List<Hotel> findAll();

    @Query("""
                SELECT b.name as key, COUNT(h) as count
                FROM Hotel h
                JOIN h.brand b
                WHERE b.name IS NOT NULL
                GROUP BY b.name
            """)
    List<HistogramProjection> countByBrand();

    @Query("""
                SELECT h.address.city as key, COUNT(h) as count
                FROM Hotel h
                WHERE h.address.city IS NOT NULL
                GROUP BY h.address.city
            """)
    List<HistogramProjection> countByCity();

    @Query("""
                SELECT h.address.country as key, COUNT(h) as count
                FROM Hotel h
                WHERE h.address.country IS NOT NULL
                GROUP BY h.address.country
            """)
    List<HistogramProjection> countByCountry();

    @Query("""
                SELECT a.name as key, COUNT(ha) as count
                FROM HotelAmenity ha
                JOIN ha.amenity a
                WHERE a.name IS NOT NULL
                GROUP BY a.name
                ORDER BY COUNT(ha) DESC
            """)
    List<HistogramProjection> countByAmenities();
}