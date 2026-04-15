package by.skodin.hotel.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(name = "HotelCreate", description = "Payload to create a new hotel")
public record HotelCreateDto(
        @Schema(description = "Hotel name", example = "DoubleTree by Hilton Minsk")
        @NotBlank(message = "Name must not be blank")
        String name,
        @Schema(description = "Hotel description", example = "Modern hotel in city center with great service")
        @Size(max = 2000, message = "Description must be at most 2000 characters")
        String description,
        @Schema(description = "Brand name", example = "Hilton")
        @NotBlank(message = "Brand must not be blank")
        String brand,
        @Schema(description = "Hotel address")
        @Valid
        AddressDto address,
        @Schema(description = "Contact details")
        @Valid
        ContactsDto contacts,
        @Schema(description = "Check-in / check-out time information")
        @Valid
        ArrivalTimeDto arrivalTime
) {}