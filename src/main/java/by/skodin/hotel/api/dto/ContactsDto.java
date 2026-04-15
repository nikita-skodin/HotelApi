package by.skodin.hotel.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Schema(name = "Contacts", description = "Contact details for the hotel")
public record ContactsDto(
        @Schema(description = "Phone number in format +375 XX XXX-XX-XX", example = "+375 11 123-45-67")
        @Pattern(
                regexp = "^\\+375 \\d{2} \\d{3}-\\d{2}-\\d{2}$",
                message = "Phone must match format +375 XX XXX-XX-XX"
        )
        String phone,

        @Schema(description = "Email address", example = "info@hotel.example")
        @Email(message = "Email must be valid")
        @NotBlank(message = "Email must not be blank")
        String email
) {
}