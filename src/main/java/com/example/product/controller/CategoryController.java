package com.example.product.controller;


import com.example.product.dto.CategoryDTO;
import com.example.product.entity.Category;
import com.example.product.exception.CategoryAlreadyExistException;
import com.example.product.service.CategoryService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(
        name="category Rest API curd operation",
        description = "category Rest API curd operation"
)
@RestController
@RequestMapping("/api/categories")
@AllArgsConstructor
public class CategoryController {


    private CategoryService categoryService;

    //get all category
    @GetMapping
    public List<CategoryDTO> getAllCategory(){
        return categoryService.getAllCategory();
    }
    //add category
    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_admin')")
//    public ResponseEntity<CategoryDTO>  ?-> represent generic type
    public ResponseEntity<CategoryDTO>  createCategory(@RequestBody CategoryDTO categoryDTO){

        /*
        1->  way to handle exception
        try{
            CategoryDTO savedCategory= categoryService.createCategory(categoryDTO);
            return new ResponseEntity<>(savedCategory, HttpStatus.CREATED) ;

        }catch (CategoryAlreadyExistException e){
            return  new ResponseEntity<>(e.getMessage(),HttpStatus.CONFLICT);
        }
        2-> using GlobalExceptionHandler

         */
        return new ResponseEntity<>(categoryService.createCategory(categoryDTO), HttpStatus.CREATED) ;
    }
    //get by id

    @GetMapping("/{id}")
    public  CategoryDTO getCategoryById(@PathVariable Long id){
        return categoryService.getCategorybyId(id);

    }
    //delete category

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_admin')")
    public String deleteCategory(@PathVariable Long id){
        return categoryService.deleteCategory(id);
    }



}
