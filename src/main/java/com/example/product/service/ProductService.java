package com.example.product.service;

import com.example.product.dto.ProductDTO;
import com.example.product.entity.Category;
import com.example.product.entity.Product;
import com.example.product.exception.CategoryNotFoundException;
import com.example.product.mapper.ProductMapper;
import com.example.product.repository.CategoryRepository;
import com.example.product.repository.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@AllArgsConstructor
public class ProductService {

    private ProductRepository productRepository;
    private CategoryRepository categoryRepository;

    // Create Products
    public ProductDTO CreateProduct(ProductDTO productDTO) {
        Category category = categoryRepository.findById(productDTO.getCategoryId())
                .orElseThrow(() -> new CategoryNotFoundException("Category Not found"));

        // DTO -- entity
        Product product = ProductMapper.toProductEntity(productDTO, category);

        product = productRepository.save(product);
        ProductDTO productDTO1 = ProductMapper.toproductDTO(product);
        return productDTO1;
    }

    // Get all Products
    public List<ProductDTO> getAllProducts() {
        List<ProductDTO> productDTOList = productRepository.findAll()
                .stream().map(ProductMapper::toproductDTO).toList();

        return productDTOList;
    }

    // Get product by id
    public ProductDTO getProductById(Long id) {
        Product product = productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product Not found"));

        return ProductMapper.toproductDTO(product);
    }

    // Delete Product
    @Transactional
    public String deleteProduct(Long id) {

        System.out.println(id);
        Product p1 = productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product Not Found"));

        // Remove product from category's list to avoid cascade issues
        Category category = p1.getCategory();
        if (category != null && category.getProductList() != null) {
            category.getProductList().remove(p1);
        }

        productRepository.delete(p1);

        // productRepository.deleteById(id);
        return "Product with id " + id + " deleted";
    }

    // Update
    public ProductDTO updateProduct(Long id, ProductDTO productDTO) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product Not Found"));

        Category category = categoryRepository.findById(productDTO.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category Not found"));

        product.setName(productDTO.getName());
        product.setDescription(productDTO.getDescription());
        product.setPrice(productDTO.getPrice());
        product.setCategory(category);

        productRepository.save(product);

        return ProductMapper.toproductDTO(product);

    }

}
