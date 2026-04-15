package by.skodin.hotel.persistence.service.impl;

import by.skodin.hotel.common.persistence.impl.BasePersistenceService;
import by.skodin.hotel.persistence.model.Hotel;
import by.skodin.hotel.persistence.repository.HistogramProjection;
import by.skodin.hotel.persistence.repository.HotelRepository;
import by.skodin.hotel.persistence.service.HotelPersistenceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class HotelPersistenceServiceImpl extends BasePersistenceService<Hotel> implements HotelPersistenceService {

    private final HotelRepository repository;

    @Autowired
    public HotelPersistenceServiceImpl(final HotelRepository repository) {
        super(repository);
        this.repository = repository;
    }

    @Override
    public Optional<Hotel> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<Hotel> findAll() {
        return repository.findAll();
    }

    @Override
    public List<Hotel> findAll(Specification<Hotel> spec) {
        return repository.findAll(spec);
    }

    @Override
    public List<HistogramProjection> countByBrand() {
        return repository.countByBrand();
    }

    @Override
    public List<HistogramProjection> countByCity() {
        return repository.countByCity();
    }

    @Override
    public List<HistogramProjection> countByCountry() {
        return repository.countByCountry();
    }

    @Override
    public List<HistogramProjection> countByAmenities() {
        return repository.countByAmenities();
    }
}

