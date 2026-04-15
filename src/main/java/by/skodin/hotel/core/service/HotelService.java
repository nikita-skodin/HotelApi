package by.skodin.hotel.core.service;

import by.skodin.hotel.api.dto.HotelCreateDto;
import by.skodin.hotel.api.dto.HotelFullDto;
import by.skodin.hotel.api.dto.HotelShortDto;
import by.skodin.hotel.api.mapper.HotelMapper;
import by.skodin.hotel.common.exception.BadRequestException;
import by.skodin.hotel.common.exception.NotFoundException;
import by.skodin.hotel.persistence.specification.HotelSpecification;
import by.skodin.hotel.persistence.model.Amenity;
import by.skodin.hotel.persistence.model.Brand;
import by.skodin.hotel.persistence.model.Hotel;
import by.skodin.hotel.persistence.repository.HistogramProjection;
import by.skodin.hotel.persistence.service.HotelPersistenceService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class HotelService {

    private final HotelMapper mapper;
    private final BrandService brandService;
    private final AmenityService amenityService;
    private final HotelPersistenceService hotelPersistenceService;

    public List<HotelShortDto> getAll() {
        return hotelPersistenceService.findAll()
                .stream()
                .map(mapper::toShortDto)
                .toList();
    }

    public HotelFullDto getById(Long id) {
        Hotel hotel = hotelPersistenceService.findById(id)
                .orElseThrow(() -> new NotFoundException("Hotel not found"));

        return mapper.toFullDto(hotel);
    }

    @Transactional
    public HotelShortDto create(HotelCreateDto dto) {
        Hotel hotel = mapper.toEntity(dto);

        Brand brand = brandService.getOrCreate(dto.brand());
        hotel.setBrand(brand);

        hotelPersistenceService.create(hotel);

        return mapper.toShortDto(hotel);
    }

    @Transactional
    public void addAmenities(Long id, Set<String> names) {
        Hotel hotel = hotelPersistenceService.findById(id)
                .orElseThrow(() -> new NotFoundException("Hotel not found"));

        Set<Long> existingAmenityIds = hotel.getAmenities().stream()
                .map(ha -> ha.getAmenity().getId())
                .collect(Collectors.toSet());

        for (String name : names) {
            Amenity amenity = amenityService.getOrCreate(name);

            if (existingAmenityIds.contains(amenity.getId())) {
                continue;
            }

            hotel.addAmenity(amenity);
        }

        hotelPersistenceService.create(hotel);
    }

    public List<HotelShortDto> search(String name, String brand, String city,
                                      String country, List<String> amenities) {

        Specification<Hotel> spec = HotelSpecification.byParams(
                name, brand, city, country, amenities
        );

        return hotelPersistenceService.findAll(spec)
                .stream()
                .map(mapper::toShortDto)
                .toList();
    }

    public Map<String, Long> getHistogram(String param) {
        return switch (param.toLowerCase()) {

            case "brand" -> toMap(hotelPersistenceService.countByBrand());

            case "city" -> toMap(hotelPersistenceService.countByCity());

            case "country" -> toMap(hotelPersistenceService.countByCountry());

            case "amenities" -> toMap(hotelPersistenceService.countByAmenities());

            default -> throw new BadRequestException("Invalid histogram param");
        };
    }

    private Map<String, Long> toMap(List<HistogramProjection> list) {
        return list.stream()
                .collect(Collectors.toMap(
                        HistogramProjection::getKey,
                        HistogramProjection::getCount
                ));
    }
}