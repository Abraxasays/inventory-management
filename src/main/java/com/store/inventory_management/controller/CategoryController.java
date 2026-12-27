package com.store.inventory_management.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.store.inventory_management.domain.CategoryDTO;

import com.store.inventory_management.service.CategoryService;

@RestController
@RequestMapping("/api")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @GetMapping("/category")
    public ResponseEntity<List<CategoryDTO>> getCategory() {

        return new ResponseEntity<>(categoryService.getAllCategories(), HttpStatusCode.valueOf(200));
    }
    
    @PostMapping("/category")
    public ResponseEntity<CategoryDTO> createCategory(@RequestBody CategoryDTO category) {

        return new ResponseEntity<>(categoryService.addCategory(category), HttpStatusCode.valueOf(200));
    
    }
}