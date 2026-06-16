package korebit.repository;

import korebit.dto.Response;

import java.util.List;
import java.util.Optional;

public interface Repository {

    public abstract Optional<?> findById(int id);

    public abstract Response save(Object entity);

    public abstract Response update(Object entity);

    public abstract Response delete(Object entity);
    public abstract List<?> getAll();
}
