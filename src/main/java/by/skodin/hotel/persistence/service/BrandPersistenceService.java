package by.skodin.hotel.persistence.service;

import by.skodin.hotel.common.persistence.PersistenceService;
import by.skodin.hotel.persistence.model.Brand;

import java.util.Optional;

public interface BrandPersistenceService extends PersistenceService<Brand> {
    Optional<Brand> findByName(String name);
}