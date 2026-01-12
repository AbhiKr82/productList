package com.example.product.mapper;

import com.example.product.dto.CategoryDTO;
import com.example.product.entity.Category;

import java.util.List;

public class CategoryMapper {
    public static Category toCategoryEntity(CategoryDTO categoryDTO){
        Category category= new Category();
        category.setName(categoryDTO.getName());
        return category;
    }

    public static CategoryDTO toCategoryDTO(Category category){
        if(category==null) return null;
        CategoryDTO categoryDTO= new CategoryDTO();

        categoryDTO.setId(category.getId());
        categoryDTO.setName(category.getName());
        categoryDTO.setProductDTOList(
                category.getProductList().stream().map(ProductMapper::toproductDTO).toList()

        );

        return categoryDTO;
    }
}
