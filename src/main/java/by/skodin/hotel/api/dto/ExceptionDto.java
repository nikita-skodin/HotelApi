package by.skodin.hotel.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.Map;

@Schema(name = "Error", description = "Standard API error response")
public record ExceptionDto(
        @Schema(description = "Error message", example = "Hotel not found")
        String message,
        @Schema(description = "HTTP status code", example = "404")
        Integer code,
        @Schema(description = "Validation errors (field -> message)", example = "{\"name\":\"Name must not be blank\"}")
        Map<String, String> errors
) {
    public ExceptionDto(final String message, final Integer code) {
        this(message, code, Map.of());
    }
}