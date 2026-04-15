package by.skodin.hotel.api;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class Path {

    public static final String PROPERTY_VIEW = "/property-view";

    public static final String HOTELS = "/hotels";
    public static final String HOTEL_BY_ID = "/hotels/{id}";
    public static final String HOTEL_AMENITIES = "/hotels/{id}/amenities";

    public static final String SEARCH = "/search";
    public static final String HISTOGRAM = "/histogram/{param}";
}