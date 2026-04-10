package com.challenge.immfly.infrastructure.controller.web;

import com.challenge.immfly.application.FindCategoryUseCase;
import com.challenge.immfly.domain.model.Category;
import com.challenge.immfly.infrastructure.controller.web.response.CategoryResponse;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@RestController
@AllArgsConstructor
@RequestMapping(value = "/api/v1/categories", produces = APPLICATION_JSON_VALUE)
public class FindCategoryController {

    private final FindCategoryUseCase findCategoryUseCase;

    @GetMapping()
    @ResponseStatus(HttpStatus.OK)
    public List<CategoryResponse> findAllCategories() {
        List<Category> categories = findCategoryUseCase.findAll();
        return categories.stream()
                .map(category -> new CategoryResponse(category.id(), category.name(), category.parentId()))
                .toList();
    }

}
