package org.cap.categoriesandproducts.controller;

import lombok.AllArgsConstructor;
import org.cap.categoriesandproducts.dto.CategoryDto;
import org.cap.categoriesandproducts.service.CategoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/categories")
public class CategoryController {
    private CategoryService categoryService;

    @GetMapping
    public List<CategoryDto> getCategories() {
        return categoryService.getCategories();
    }

    @GetMapping("/{id}/products")
    public CategoryDto getCategoryWithProducts(@PathVariable Long id) {
        return categoryService.getCategoryWithProducts(id);
    }

    @GetMapping("/{id}")
    public CategoryDto getCategoryById(@PathVariable long id){
        return categoryService.getCategory(id);
    }

    @DeleteMapping("/{id}")
    public void deleteCategory(@PathVariable long id){
        categoryService.deleteCategory(id);
    }

    @PutMapping("/{id}")
    public void updateCategory(@PathVariable long id, @RequestBody CategoryDto productDto){
        categoryService.updateCategory(id, productDto);
    }

    @PostMapping
    public void createCategory(@RequestBody CategoryDto productDto){
        categoryService.saveCategory(productDto);
    }
}
