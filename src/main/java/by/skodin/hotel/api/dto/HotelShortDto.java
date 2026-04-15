package by.skodin.hotel.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "HotelShort", description = "Short hotel representation used in lists")
public record HotelShortDto(
    @Schema(description = "Hotel id", example = "1")
    Long id,
    @Schema(description = "Hotel name", example = "DoubleTree by Hilton Minsk")
    String name,
    @Schema(description = "Short description", example = "Modern hotel in city center")
    String description,
    @Schema(description = "Formatted address string", example = "220004, Belarus, Minsk, Pobediteley Ave, 9")
    String address,
    @Schema(description = "Contact phone", example = "+375 29 123-45-67")
    String phone
) {}