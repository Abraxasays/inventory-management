package com.store.inventory_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.store.inventory_management.entity.CategoryEntity;




public interface CategoryRepository extends JpaRepository<CategoryEntity,Integer> {
                

}

//since JPARepository already has predefined methods for CRUD operations, we don't need to define any methods here. 
// Hence, we use interface instead of class. 
