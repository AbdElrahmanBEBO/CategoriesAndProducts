package org.cap.categoriesandproducts.dto.mapper;

import java.util.List;

public interface Mapper<Entity, Dto>{
    Dto toDto(Entity entity);
    List<Dto> toDto(List<Entity> entity);
    Entity toEntity(Dto dto);
}
