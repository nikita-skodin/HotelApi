package by.skodin.hotel.api.mapper;

import by.skodin.hotel.persistence.model.HotelAmenity;
import org.mapstruct.Mapper;
import org.mapstruct.Named;

import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface AmenityMapper {
    @Named("amenityName")
    default String toName(HotelAmenity hotelAmenity) {
        if (hotelAmenity == null || hotelAmenity.getAmenity() == null) {
            return null;
        }
        return hotelAmenity.getAmenity().getName();
    }

    @Named("amenityNames")
    default Set<String> toNames(Set<HotelAmenity> amenities) {
        if (amenities == null) return Set.of();
        return amenities.stream().map(this::toName).collect(Collectors.toSet());
    }
}