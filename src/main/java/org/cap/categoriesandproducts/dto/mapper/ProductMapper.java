package org.cap.categoriesandproducts.dto.mapper;

import org.cap.categoriesandproducts.dto.ProductDto;
import org.cap.categoriesandproducts.model.Product;
import org.mapstruct.Mapping;

import java.util.List;

@org.mapstruct.Mapper(componentModel = "spring")
public interface ProductMapper extends Mapper<Product, ProductDto> {
    @Override
    @Mapping(source = "category.id", target = "categoryId")
    ProductDto toDto(Product product);

    @Override
    @Mapping(source = "categoryId", target = "category.id")
    Product toEntity(ProductDto productDto);
}
