package by.skodin.hotel.persistence.exception;

public class PersistenceServiceException extends RuntimeException {

    public PersistenceServiceException(final String message) {
        super(message);
    }

    public PersistenceServiceException(final Throwable cause) {
        super(cause);
    }

    public PersistenceServiceException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
