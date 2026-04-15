package by.skodin.hotel.core.service;

import by.skodin.hotel.persistence.model.Brand;
import by.skodin.hotel.persistence.service.BrandPersistenceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class BrandService {

    private final BrandPersistenceService brandPersistenceService;

    public Brand getOrCreate(String name) {
        return brandPersistenceService.findByName(name)
                .orElseGet(() -> {
                    Brand newBrand = new Brand();
                    newBrand.setName(name);
                    return brandPersistenceService.create(newBrand);
                });
    }
}