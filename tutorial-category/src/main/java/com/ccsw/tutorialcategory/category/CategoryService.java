package com.ccsw.tutorialcategory.category;

import com.ccsw.tutorialcategory.category.model.Category;
import com.ccsw.tutorialcategory.category.model.CategoryDto;

import java.util.List;

public interface CategoryService {

    Category get(Long id);

    List<Category> findAll();

    void save(Long id, CategoryDto categoryDTO);

    void delete(Long id) throws Exception;
}
