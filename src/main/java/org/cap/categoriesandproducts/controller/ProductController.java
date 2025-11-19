package org.cap.categoriesandproducts.controller;

import lombok.AllArgsConstructor;
import org.cap.categoriesandproducts.dto.ProductDto;
import org.cap.categoriesandproducts.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/products")
public class ProductController {
    private ProductService productService;

    @GetMapping
    public List<ProductDto> getProducts() {
        return productService.getProducts();
    }

    @GetMapping("/{id}")
    public ProductDto getProductById(@PathVariable long id){
        return productService.getProduct(id);
    }

    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable long id){
        productService.deleteProduct(id);
    }

    @PutMapping("/{id}")
    public void updateProduct(@PathVariable long id, @RequestBody ProductDto productDto){
        productService.updateProduct(id, productDto);
    }

    @PostMapping
    public void createProduct(@RequestBody ProductDto productDto){
        productService.saveProduct(productDto);
    }
}
