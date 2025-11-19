package org.cap.categoriesandproducts.repository;

import org.cap.categoriesandproducts.model.Category;
import org.cap.categoriesandproducts.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepo extends JpaRepository<Product,Long> {
    List<Product> findProductsByCategory(Category category);
}
