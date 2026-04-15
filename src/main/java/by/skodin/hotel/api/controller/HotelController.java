package by.skodin.hotel.api.controller;

import by.skodin.hotel.api.dto.HotelCreateDto;
import by.skodin.hotel.api.dto.ExceptionDto;
import by.skodin.hotel.api.dto.HotelFullDto;
import by.skodin.hotel.api.dto.HotelShortDto;
import by.skodin.hotel.core.service.HotelService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.headers.Header;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static by.skodin.hotel.api.Path.HISTOGRAM;
import static by.skodin.hotel.api.Path.HOTELS;
import static by.skodin.hotel.api.Path.HOTEL_AMENITIES;
import static by.skodin.hotel.api.Path.HOTEL_BY_ID;
import static by.skodin.hotel.api.Path.PROPERTY_VIEW;
import static by.skodin.hotel.api.Path.SEARCH;

@Validated
@RestController
@RequestMapping(PROPERTY_VIEW)
@RequiredArgsConstructor
@Tag(name = "Hotels", description = "Operations for searching and managing hotels")
public class HotelController {

    private final HotelService hotelService;

    @GetMapping(HOTELS)
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Get all hotels", description = "Returns a short representation of all hotels.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Hotels list returned",
                    content = @Content(schema = @Schema(implementation = HotelShortDto.class))),
            @ApiResponse(responseCode = "500", description = "Unexpected error",
                    content = @Content(schema = @Schema(implementation = ExceptionDto.class)))
    })
    public List<HotelShortDto> getAll() {
        return hotelService.getAll();
    }

    @GetMapping(HOTEL_BY_ID)
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Get hotel by id", description = "Returns a full representation of a hotel by its id.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Hotel returned",
                    content = @Content(schema = @Schema(implementation = HotelFullDto.class))),
            @ApiResponse(responseCode = "404", description = "Hotel not found",
                    content = @Content(schema = @Schema(implementation = ExceptionDto.class))),
            @ApiResponse(responseCode = "500", description = "Unexpected error",
                    content = @Content(schema = @Schema(implementation = ExceptionDto.class)))
    })
    public HotelFullDto getById(
            @Parameter(description = "Hotel id", example = "1")
            @PathVariable final Long id
    ) {
        return hotelService.getById(id);
    }

    @PostMapping(HOTELS)
    @Operation(summary = "Create hotel", description = "Creates a hotel and returns its short representation.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Hotel created",
                    headers = @Header(name = "Location", description = "URL of created hotel",
                            schema = @Schema(type = "string", example = "/property-view/hotels/1")),
                    content = @Content(schema = @Schema(implementation = HotelShortDto.class))),
            @ApiResponse(responseCode = "400", description = "Validation error",
                    content = @Content(schema = @Schema(implementation = ExceptionDto.class))),
            @ApiResponse(responseCode = "500", description = "Unexpected error",
                    content = @Content(schema = @Schema(implementation = ExceptionDto.class)))
    })
    public ResponseEntity<HotelShortDto> create(
            @Valid @RequestBody HotelCreateDto dto
    ) {
        HotelShortDto created = hotelService.create(dto);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.id())
                .toUri();

        return ResponseEntity.created(location).body(created);
    }

    @PostMapping(HOTEL_AMENITIES)
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Add amenities to a hotel",
            description = "Adds amenities to a hotel by id. Existing amenities are ignored.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Amenities added"),
            @ApiResponse(responseCode = "400", description = "Invalid request",
                    content = @Content(schema = @Schema(implementation = ExceptionDto.class))),
            @ApiResponse(responseCode = "404", description = "Hotel not found",
                    content = @Content(schema = @Schema(implementation = ExceptionDto.class))),
            @ApiResponse(responseCode = "500", description = "Unexpected error",
                    content = @Content(schema = @Schema(implementation = ExceptionDto.class)))
    })
    public void addAmenities(
            @Parameter(description = "Hotel id", example = "1")
            @PathVariable final Long id,
            @Parameter(description = "Set of amenity names", example = "[\"wifi\",\"parking\",\"spa\"]")
            @RequestBody Set<String> amenities
    ) {
        hotelService.addAmenities(id, amenities);
    }

    @GetMapping(SEARCH)
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Search hotels",
            description = "Search hotels by optional filters. All filters are combined with AND.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Hotels found",
                    content = @Content(schema = @Schema(implementation = HotelShortDto.class))),
            @ApiResponse(responseCode = "500", description = "Unexpected error",
                    content = @Content(schema = @Schema(implementation = ExceptionDto.class)))
    })
    public List<HotelShortDto> search(
            @Parameter(description = "Hotel name (partial match)", example = "Hilton")
            @RequestParam(required = false) String name,
            @Parameter(description = "Brand name", example = "Hilton")
            @RequestParam(required = false) String brand,
            @Parameter(description = "City", example = "Minsk")
            @RequestParam(required = false) String city,
            @Parameter(description = "Country", example = "Belarus")
            @RequestParam(required = false) String country,
            @Parameter(description = "List of required amenities", example = "wifi")
            @RequestParam(required = false) List<String> amenities
    ) {
        return hotelService.search(name, brand, city, country, amenities);
    }

    @GetMapping(HISTOGRAM)
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Get histogram by parameter",
            description = "Returns a histogram (key -> count) for one of supported params: brand, city, country, amenities.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Histogram returned",
                    content = @Content(schema = @Schema(implementation = Map.class))),
            @ApiResponse(responseCode = "400", description = "Invalid histogram param",
                    content = @Content(schema = @Schema(implementation = ExceptionDto.class))),
            @ApiResponse(responseCode = "500", description = "Unexpected error",
                    content = @Content(schema = @Schema(implementation = ExceptionDto.class)))
    })
    public Map<String, Long> histogram(
            @Parameter(
                    description = "Histogram dimension",
                    schema = @Schema(allowableValues = {"brand", "city", "country", "amenities"}),
                    example = "city"
            )
            @PathVariable String param
    ) {
        return hotelService.getHistogram(param);
    }
}