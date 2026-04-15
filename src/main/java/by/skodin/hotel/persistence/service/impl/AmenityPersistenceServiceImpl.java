package by.skodin.hotel.persistence.service.impl;

import by.skodin.hotel.common.persistence.impl.BasePersistenceService;
import by.skodin.hotel.persistence.model.Amenity;
import by.skodin.hotel.persistence.repository.AmenityRepository;
import by.skodin.hotel.persistence.service.AmenityPersistenceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional
public class AmenityPersistenceServiceImpl extends BasePersistenceService<Amenity> implements AmenityPersistenceService {

    private final AmenityRepository repository;

    @Autowired
    public AmenityPersistenceServiceImpl(final AmenityRepository repository) {
        super(repository);
        this.repository = repository;
    }

    @Override
    public Optional<Amenity> findByName(final String name) {
        return repository.findByName(name);
    }
}

