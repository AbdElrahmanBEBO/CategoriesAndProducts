package org.cap.categoriesandproducts.repository;

import org.cap.categoriesandproducts.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepo extends JpaRepository<Category, Long> {
}
