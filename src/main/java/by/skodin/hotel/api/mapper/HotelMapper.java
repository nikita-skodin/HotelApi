package by.skodin.hotel.api.mapper;

import by.skodin.hotel.api.dto.HotelCreateDto;
import by.skodin.hotel.api.dto.HotelFullDto;
import by.skodin.hotel.api.dto.HotelShortDto;
import by.skodin.hotel.persistence.model.Hotel;
import by.skodin.hotel.persistence.model.embedded.Address;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(
        componentModel = "spring",
        uses = {
                AmenityMapper.class,
                AddressMapper.class,
                ContactsMapper.class,
                ArrivalTimeMapper.class
        }
)
public interface HotelMapper {

    @Mapping(target = "address", expression = "java(formatAddress(hotel.getAddress()))")
    @Mapping(target = "phone", source = "contacts.phone")
    HotelShortDto toShortDto(Hotel hotel);

    @Mapping(
            target = "amenities",
            source = "amenities",
            qualifiedByName = "amenityNames"
    )
    @Mapping(target = "brand", expression = "java(hotel.getBrand().getName())")
    HotelFullDto toFullDto(Hotel hotel);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "amenities", ignore = true)
    @Mapping(target = "brand", ignore = true)
    Hotel toEntity(HotelCreateDto dto);

    default String formatAddress(Address a) {
        if (a == null) return null;

        return a.getHouseNumber() + " " +
                a.getStreet() + ", " +
                a.getCity() + ", " +
                a.getPostCode() + ", " +
                a.getCountry();
    }
}