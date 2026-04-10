package com.challenge.immfly.application;

import com.challenge.immfly.domain.model.Category;
import com.challenge.immfly.domain.port.CategoryPort;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@AllArgsConstructor
@Component
public class FindCategoryUseCase {

    private final CategoryPort categoryPort;

    public List<Category> findAll() {
        return categoryPort.findAll();
    }

}
