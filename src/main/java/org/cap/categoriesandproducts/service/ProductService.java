package org.cap.categoriesandproducts.service;


import lombok.AllArgsConstructor;
import org.cap.categoriesandproducts.dto.ProductDto;
import org.cap.categoriesandproducts.dto.mapper.ProductMapper;
import org.cap.categoriesandproducts.model.Category;
import org.cap.categoriesandproducts.model.Product;
import org.cap.categoriesandproducts.repository.CategoryRepo;
import org.cap.categoriesandproducts.repository.ProductRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@AllArgsConstructor
@Service
public class ProductService {
    private ProductRepo productRepo;
    private CategoryRepo categoryRepo;

    private ProductMapper productMapper;

    public List<ProductDto> getProducts() {
        return productMapper.toDto(productRepo.findAll());
    }

    public ProductDto getProduct(long id) {
        return productMapper.toDto(productRepo.findById(id).orElse(null));
    }

    public void saveProduct(ProductDto newProductDto) {
        Category category = categoryRepo.findById(newProductDto.getCategoryId()).orElse(null);

        productRepo.save(Product.builder()
                .id(newProductDto.getId())
                .name(newProductDto.getName())
                .sellPrice(newProductDto.getSellPrice())
                .costPrice(newProductDto.getCostPrice())
                .description(newProductDto.getDescription())
                .category(category)
                .build()
        );
    }

    public void updateProduct(Long id, ProductDto newProductDto) {
        Category category = categoryRepo.findById(id).orElse(null);

        productRepo.findById(id).ifPresent(p -> {
            p.setName(newProductDto.getName());
            p.setDescription(newProductDto.getDescription());
            p.setCostPrice(newProductDto.getCostPrice());
            p.setSellPrice(newProductDto.getSellPrice());
            p.setCategory(category);

            productRepo.save(p);
        });
    }

    public void deleteProduct(long id) {
        productRepo.deleteById(id);
    }
}
