package com.example.common.base;

import com.example.common.api.R;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.io.Serializable;
import java.util.List;

/**
 * AI-Friendly Base Controller
 * Provides standardized endpoint patterns for AI to follow.
 */
@RequiredArgsConstructor
public abstract class BaseController<S extends BaseService<?, T>, T> {

    protected final S service;

    @Operation(summary = "Get by ID")
    @GetMapping("/{id}")
    public R<T> getById(@PathVariable Serializable id) {
        return R.ok(service.getById(id));
    }

    @Operation(summary = "Save or Update")
    @PostMapping
    public R<Boolean> saveOrUpdate(@RequestBody T entity) {
        return R.ok(service.saveOrUpdate(entity));
    }

    @Operation(summary = "Delete by ID")
    @DeleteMapping("/{id}")
    public R<Boolean> deleteById(@PathVariable Serializable id) {
        return R.ok(service.removeById(id));
    }

    @Operation(summary = "List all")
    @GetMapping("/list")
    public R<List<T>> list() {
        return R.ok(service.list());
    }
}
