package com.example.product.controller;


import com.example.product.dto.ProductDTO;
import com.example.product.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// using swagger
@Tag(
        name="Products Rest API curd operation",
        description = "Products Rest API curd operation"
)
@RestController
@RequestMapping("/api/products")
@AllArgsConstructor
public class ProductController {

   private ProductService productService;



    //createProducts
    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_seller')")
    public ResponseEntity createProduct(@RequestBody ProductDTO productDTO){
        productDTO = productService.CreateProduct(productDTO);
        return new ResponseEntity<>(productDTO, HttpStatus.CREATED);
    }
    //getProducts
    // using swagger
    @Operation(
            summary = "To fetch all products ",
            description = "To fetch all products from database"
    )
    @GetMapping
    public List<ProductDTO> getAllProducts(){
        return productService.getAllProducts();
    }
    // get by id
    // using swagger
    @Operation(
            summary = "To fetch all products by id ",
            description = "To fetch all products from database by id"
    )
    @GetMapping("/{id}")
    public ProductDTO getProductById(@PathVariable Long id){
        return productService.getProductById(id);
    }

    // delete
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_seller')")
    public String deleteProduct(@PathVariable Long id){
        return productService.deleteProduct(id);
    }
    //update
    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_seller')")
    public ProductDTO updateProduct(@PathVariable Long id,@RequestBody  ProductDTO productDTO){
        return productService.updateProduct(id,productDTO);
    }

}
