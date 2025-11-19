package org.cap.categoriesandproducts.service;

import lombok.AllArgsConstructor;
import org.cap.categoriesandproducts.dto.CategoryDto;
import org.cap.categoriesandproducts.dto.ProductDto;
import org.cap.categoriesandproducts.dto.mapper.CategoryMapper;
import org.cap.categoriesandproducts.dto.mapper.ProductMapper;
import org.cap.categoriesandproducts.model.Category;
import org.cap.categoriesandproducts.model.Product;
import org.cap.categoriesandproducts.repository.CategoryRepo;
import org.cap.categoriesandproducts.repository.ProductRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class CategoryService {
    private CategoryRepo categoryRepo;
    private ProductRepo productRepo;

    private CategoryMapper categoryMapper;
    private ProductMapper productMapper;

    public List<CategoryDto> getCategories() {
        return categoryMapper.toDto(categoryRepo.findAll());
    }

    public CategoryDto getCategory(long id) {
        return categoryMapper.toDto(categoryRepo.findById(id).orElse(null));
    }

    public void saveCategory(CategoryDto newCategoryDto) {
        categoryRepo.save(Category.builder()
                .id(newCategoryDto.getId())
                .name(newCategoryDto.getName())
                .description(newCategoryDto.getDescription())
                .build()
        );
    }

    public void updateCategory(Long id, CategoryDto newCategoryDto) {
        categoryRepo.findById(id).ifPresent(p -> {
            p.setName(newCategoryDto.getName());
            p.setDescription(newCategoryDto.getDescription());

            categoryRepo.save(p);
        });
    }

    public void deleteCategory(long id) {
        categoryRepo.deleteById(id);
    }

    public CategoryDto getCategoryWithProducts(Long id) {
        Category category = categoryRepo.findById(id).orElse(null);

        CategoryDto categoryDto = categoryMapper.toDto(category);

        categoryDto.setProducts(productRepo.findProductsByCategory(category).stream().map(productMapper::toDto).toList());

        return categoryDto;
    }
}
