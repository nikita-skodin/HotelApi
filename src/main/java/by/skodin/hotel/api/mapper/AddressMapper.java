package by.skodin.hotel.api.mapper;

import by.skodin.hotel.api.dto.AddressDto;
import by.skodin.hotel.persistence.model.embedded.Address;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AddressMapper {
    AddressDto toDto(Address address);
}