package com.store.inventory_management.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.store.inventory_management.domain.CategoryDTO;

import com.store.inventory_management.entity.CategoryEntity;
import com.store.inventory_management.repository.CategoryRepository;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    
    public CategoryDTO addCategory(CategoryDTO dto) {

        CategoryEntity entity = new CategoryEntity();

        entity.setCategoryName(dto.getCategoryName());

        var category =  categoryRepository.save(entity);
        dto.setCategoryId(category.getCategoryId());
        return dto; 
    }

    public List<CategoryDTO> getAllCategories() {
        List<CategoryEntity> categories = categoryRepository.findAll();
        List<CategoryDTO> categoryDTOs = new ArrayList<>();

        for (CategoryEntity category : categories) {
            CategoryDTO dto = new CategoryDTO();
            dto.setCategoryId(category.getCategoryId());
            dto.setCategoryName(category.getCategoryName());
            categoryDTOs.add(dto);
        }

        return categoryDTOs;
    }
}
