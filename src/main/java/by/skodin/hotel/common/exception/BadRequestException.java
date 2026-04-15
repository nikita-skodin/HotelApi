package by.skodin.hotel.common.exception;

public class BadRequestException extends HotelException {
    public BadRequestException(final String message) {
        super(message);
    }
}