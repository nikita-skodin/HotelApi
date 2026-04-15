package by.skodin.hotel.common.persistence;

import by.skodin.hotel.persistence.exception.PersistenceServiceException;

import java.util.Optional;

public interface PersistenceService<T> {

    T create(T entity) throws PersistenceServiceException;

    Optional<T> findById(Long id) throws PersistenceServiceException;

    T update(T entity) throws PersistenceServiceException;
}
