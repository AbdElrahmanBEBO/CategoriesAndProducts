package org.cap.categoriesandproducts.dto.mapper;

import org.cap.categoriesandproducts.dto.CategoryDto;
import org.cap.categoriesandproducts.dto.ProductDto;
import org.cap.categoriesandproducts.model.Category;
import org.cap.categoriesandproducts.model.Product;
import org.mapstruct.Mapping;

@org.mapstruct.Mapper(componentModel = "spring")
public interface CategoryMapper extends Mapper<Category, CategoryDto> {
}
