package com.example.product.service;

import com.example.product.dto.CategoryDTO;
import com.example.product.entity.Category;
import com.example.product.exception.CategoryAlreadyExistException;
import com.example.product.mapper.CategoryMapper;
import com.example.product.repository.CategoryRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@AllArgsConstructor
public class CategoryService {


    private CategoryRepository categoryRepository;

    //Create category
    public CategoryDTO createCategory(CategoryDTO categoryDTO){

        Category category1= categoryRepository.findByName(categoryDTO.getName());

        if(category1!=null) throw  new CategoryAlreadyExistException("This Category -> "+categoryDTO.getName()+" <- Already Exist !!");

        Category category= CategoryMapper.toCategoryEntity(categoryDTO);
        category = categoryRepository.save(category);
        CategoryDTO categoryDTO1 = CategoryMapper.toCategoryDTO(category);
        return categoryDTO1;
    }

    //getAllCategory
    public List<CategoryDTO> getAllCategory(){
//        categoryRepository.findAll(); -> return list of entity
        List<CategoryDTO> categoryDTOList = categoryRepository.findAll()
                .stream().map(CategoryMapper::toCategoryDTO).toList();

        return categoryDTOList;
    }

    //getBy Id

    public CategoryDTO getCategorybyId(Long id){
        Category category = categoryRepository.findById(id).orElseThrow(()-> new RuntimeException("Category Not found"));
        CategoryDTO categoryDTO= CategoryMapper.toCategoryDTO(category);
        return categoryDTO;
    }

    // delete
    public String  deleteCategory(Long id){
        categoryRepository.deleteById(id);
        return "Category "+id+" deleted";
    }

}
