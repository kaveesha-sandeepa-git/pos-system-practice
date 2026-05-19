package com.kaveesha.pos.system.service.impl;

import com.kaveesha.pos.system.Mapper.CategoryMapper;
import com.kaveesha.pos.system.domain.UserRole;
import com.kaveesha.pos.system.models.Category;
import com.kaveesha.pos.system.models.Store;
import com.kaveesha.pos.system.models.User;
import com.kaveesha.pos.system.payload.dto.CategoryDTO;
import com.kaveesha.pos.system.repository.CategoryRepository;
import com.kaveesha.pos.system.repository.StoreRepository;
import com.kaveesha.pos.system.repository.UserRepository;
import com.kaveesha.pos.system.service.CategoryService;
import com.kaveesha.pos.system.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.expression.ExpressionException;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final UserService userService;
    private final StoreRepository storeRepository;

    @Override
    public CategoryDTO createCategory(CategoryDTO categoryDTO) throws Exception {

        User user = userService.getCurrentUser();

        Store store = storeRepository.findById(categoryDTO.getStoreId()).orElseThrow(() -> new Exception("Store not found"));

        Category category = Category.builder()
                .store(store)
                .name(categoryDTO.getName())
                .build();

        checkAuthority(user,category.getStore());
        return (CategoryMapper.toDTO(categoryRepository.save(category)));
    }

    @Override
    public List<CategoryDTO> getCategoriesByStore(Long storeId) {
        List<Category> categories = categoryRepository.findByStoreId(storeId);
        return categories.stream().map(
                CategoryMapper::toDTO
        ).collect(Collectors.toList());
    }

    @Override
    public CategoryDTO updateCategory(Long id, CategoryDTO categoryDTO) throws Exception {

        Category category = categoryRepository.findById(id).orElseThrow(
                () -> new Exception("category not found")
        );

        User user = userService.getCurrentUser();


        category.setName(categoryDTO.getName());
        checkAuthority(user,category.getStore());

        return CategoryMapper.toDTO(categoryRepository.save(category));
    }

    @Override
    public void deleteCategory(Long id) throws Exception {
        Category category = categoryRepository.findById(id).orElseThrow(
                () -> new Exception("category not found")
        );

        User user = userService.getCurrentUser();

        checkAuthority(user,category.getStore());

        categoryRepository.delete(category);


    }

    private void checkAuthority(User user,Store store) throws Exception {
        boolean isAdmin = user.getRole().equals(UserRole.ROLE_STORE_ADMIN);

        boolean isManager = user.getRole().equals(UserRole.ROLE_STORE_MANAGER);

        boolean isSameStore = user.equals(store.getStoreAdmin());

        if(!(isAdmin && isSameStore) && !isManager){
            throw new Exception("You don't have permission to manage this category");
        }







    }
}
