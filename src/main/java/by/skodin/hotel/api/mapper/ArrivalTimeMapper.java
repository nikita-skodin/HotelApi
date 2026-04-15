package by.skodin.hotel.api.mapper;

import by.skodin.hotel.api.dto.ArrivalTimeDto;
import by.skodin.hotel.persistence.model.embedded.ArrivalTime;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ArrivalTimeMapper {
    ArrivalTimeDto toDto(ArrivalTime arrivalTime);
}