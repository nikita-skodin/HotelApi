package by.skodin.hotel.api.mapper;

import by.skodin.hotel.api.dto.ContactsDto;
import by.skodin.hotel.persistence.model.embedded.Contacts;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ContactsMapper {
    ContactsDto toDto(Contacts contacts);
}