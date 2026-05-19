package com.kaveesha.pos.system.Mapper;

import com.kaveesha.pos.system.models.Category;
import com.kaveesha.pos.system.payload.dto.CategoryDTO;

public class CategoryMapper {

    public  static CategoryDTO toDTO(Category category) {
        return CategoryDTO.builder()
                .id(category.getId())
                .name(category.getName())
                .storeId(category.getStore()!=null?category.getStore().getId():null)
                .build();
    }

}
