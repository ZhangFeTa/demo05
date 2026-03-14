package com.example.common.base;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * AI-Friendly Base Service Implementation
 * @param <M> Mapper interface
 * @param <T> Entity type
 */
public abstract class BaseService<M extends BaseMapper<T>, T> extends ServiceImpl<M, T> implements IService<T> {
    
    /**
     * AI can easily extend this service for standard CRUD logic.
     */
}
