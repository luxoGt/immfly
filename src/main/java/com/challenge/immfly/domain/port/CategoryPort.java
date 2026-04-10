package com.challenge.immfly.domain.port;

import com.challenge.immfly.domain.model.Category;

import java.util.List;

public interface CategoryPort {
    List<Category> findAll();
}

