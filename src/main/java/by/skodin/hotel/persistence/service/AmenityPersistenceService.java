package by.skodin.hotel.persistence.service;

import by.skodin.hotel.common.persistence.PersistenceService;
import by.skodin.hotel.persistence.model.Amenity;

import java.util.Optional;

public interface AmenityPersistenceService extends PersistenceService<Amenity> {
    Optional<Amenity> findByName(String name);
}