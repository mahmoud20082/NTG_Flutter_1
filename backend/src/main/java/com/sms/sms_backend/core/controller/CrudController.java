package com.sms.sms_backend.core.controller;

import jakarta.persistence.Id;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.lang.reflect.Field;

@SuppressWarnings("null")
public abstract class CrudController<T, D> {

    private final JpaRepository<T, Long> repository;
    private final Class<T> entityClass;
    private final Class<D> dtoClass;
    
    @Autowired
    protected ModelMapper modelMapper;

    protected CrudController(JpaRepository<T, Long> repository, Class<T> entityClass, Class<D> dtoClass) {
        this.repository = repository;
        this.entityClass = entityClass;
        this.dtoClass = dtoClass;
    }

    @GetMapping
    public java.util.List<D> findAll() {
        return repository.findAll().stream()
                .map(entity -> modelMapper.map(entity, dtoClass))
                .collect(java.util.stream.Collectors.toList());
    }

    @GetMapping("/{id}")
    public D findById(@PathVariable Long id) {
        T entity = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Record not found"));
        return modelMapper.map(entity, dtoClass);
    }

    @PostMapping
    public D create(@Valid @RequestBody D dto) {
        T entity = modelMapper.map(dto, entityClass);
        setEntityId(entity, null);
        T saved = repository.save(entity);
        return modelMapper.map(saved, dtoClass);
    }

    @PutMapping("/{id}")
    public D update(@PathVariable Long id, @Valid @RequestBody D dto) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Record not found");
        }
        T entity = modelMapper.map(dto, entityClass);
        setEntityId(entity, id);
        T saved = repository.save(entity);
        return modelMapper.map(saved, dtoClass);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Record not found");
        }
        repository.deleteById(id);
    }

    private void setEntityId(T entity, Long id) {
        Field idField = findIdField(entity.getClass());
        try {
            idField.setAccessible(true);
            idField.set(entity, id);
        } catch (IllegalAccessException ex) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Unable to set entity id", ex);
        }
    }

    private Field findIdField(Class<?> type) {
        Class<?> current = type;
        while (current != null) {
            for (Field field : current.getDeclaredFields()) {
                if (field.isAnnotationPresent(Id.class)) {
                    return field;
                }
            }
            current = current.getSuperclass();
        }
        throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Entity id field not found");
    }
}
