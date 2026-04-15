package by.skodin.hotel.persistence.service;

import by.skodin.hotel.common.persistence.PersistenceService;
import by.skodin.hotel.persistence.model.Hotel;
import by.skodin.hotel.persistence.repository.HistogramProjection;
import org.springframework.data.jpa.domain.Specification;

import java.util.List;

public interface HotelPersistenceService extends PersistenceService<Hotel> {

    List<Hotel> findAll();
    List<Hotel> findAll(Specification<Hotel> spec);

    List<HistogramProjection> countByBrand();
    List<HistogramProjection> countByCity();
    List<HistogramProjection> countByCountry();
    List<HistogramProjection> countByAmenities();
}