package by.skodin.hotel.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(name = "Address", description = "Postal address of the hotel")
public record AddressDto(
        @Schema(description = "House number", example = "9")
        Integer houseNumber,
        @Schema(description = "Street", example = "Pobediteley Avenue")
        @NotBlank(message = "Street must not be blank")
        String street,

        @Schema(description = "City", example = "Minsk")
        @NotBlank(message = "City must not be blank")
        String city,

        @Schema(description = "Country", example = "Belarus")
        @NotBlank(message = "Country must not be blank")
        String country,

        @Schema(description = "Postal code", example = "220004")
        @NotBlank(message = "Post code must not be blank")
        String postCode
) {}