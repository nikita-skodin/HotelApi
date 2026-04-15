package by.skodin.hotel.common.persistence.impl;

import by.skodin.hotel.common.persistence.PersistenceService;
import by.skodin.hotel.persistence.exception.PersistenceServiceException;
import lombok.AllArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Transactional(rollbackFor = PersistenceServiceException.class)
@AllArgsConstructor
public class BasePersistenceService<T> implements PersistenceService<T> {

    private final JpaRepository<T, Long> repository;

    @Override
    public T create(final T entity) throws PersistenceServiceException {
        return repository.saveAndFlush(entity);
    }

    @Transactional(readOnly = true, rollbackFor = PersistenceServiceException.class)
    @Override
    public Optional<T> findById(final Long id) throws PersistenceServiceException {
        return repository.findById(id);
    }

    @Override
    public T update(final T entity) throws PersistenceServiceException {
        return repository.saveAndFlush(entity);
    }
}