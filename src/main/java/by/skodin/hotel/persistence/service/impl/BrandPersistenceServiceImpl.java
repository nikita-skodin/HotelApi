package by.skodin.hotel.persistence.service.impl;

import by.skodin.hotel.common.persistence.impl.BasePersistenceService;
import by.skodin.hotel.persistence.model.Brand;
import by.skodin.hotel.persistence.repository.BrandRepository;
import by.skodin.hotel.persistence.service.BrandPersistenceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional
public class BrandPersistenceServiceImpl extends BasePersistenceService<Brand> implements BrandPersistenceService {

    private final BrandRepository repository;

    @Autowired
    public BrandPersistenceServiceImpl(final BrandRepository repository) {
        super(repository);
        this.repository = repository;
    }

    @Override
    public Optional<Brand> findByName(final String brandName) {
        return repository.findByName(brandName);
    }
}

