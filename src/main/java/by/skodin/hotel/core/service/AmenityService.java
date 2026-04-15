package by.skodin.hotel.core.service;

import by.skodin.hotel.persistence.model.Amenity;
import by.skodin.hotel.persistence.service.AmenityPersistenceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class AmenityService {

    private final AmenityPersistenceService amenityPersistenceService;

    public Amenity getOrCreate(String name) {
        return amenityPersistenceService.findByName(name)
                .orElseGet(() -> {
                    Amenity a = new Amenity();
                    a.setName(name);
                    return amenityPersistenceService.create(a);
                });
    }
}