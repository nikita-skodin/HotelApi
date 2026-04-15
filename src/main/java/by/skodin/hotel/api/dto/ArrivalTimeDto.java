package by.skodin.hotel.api.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

import java.time.LocalTime;

@Schema(name = "ArrivalTime", description = "Arrival and departure times for the hotel")
public record ArrivalTimeDto(

        @Schema(description = "Check-in time (HH:mm)", example = "14:00")
        @NotNull(message = "Check-in time must not be null")
        @JsonFormat(pattern = "HH:mm")
        LocalTime checkIn,

        @Schema(description = "Check-out time (HH:mm)", example = "12:00")
        @JsonFormat(pattern = "HH:mm")
        LocalTime checkOut
) {}