package by.skodin.hotel.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.Set;

@Schema(name = "HotelFull", description = "Full hotel representation")
public record HotelFullDto(
        @Schema(description = "Hotel id", example = "1")
        Long id,
        @Schema(description = "Hotel name", example = "DoubleTree by Hilton Minsk")
        String name,
        @Schema(description = "Hotel description", example = "Modern hotel in city center with great service")
        String description,
        @Schema(description = "Brand name", example = "Hilton")
        String brand,
        @Schema(description = "Hotel address")
        AddressDto address,
        @Schema(description = "Contact details")
        ContactsDto contacts,
        @Schema(description = "Check-in / check-out time information")
        ArrivalTimeDto arrivalTime,
        @Schema(description = "List of amenities", example = "[\"wifi\",\"parking\"]")
        Set<String> amenities
) {
}