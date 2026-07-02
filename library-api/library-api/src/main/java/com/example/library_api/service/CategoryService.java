package com.example.library_api.service;

import com.example.library_api.model.Category;
import com.example.library_api.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;
    public List<Category> getAllCategories(){
        return categoryRepository.findAll();
    }

    public Category CreateCategory(Category newCategory){
        return categoryRepository.save(newCategory);
    }

    public Optional<Category> getCategoryById(Long Id){
        return categoryRepository.findById(Id);
    }

    public Category UpdateCategory(Long Id, Category newCategoryData){
        Category existingCategory = categoryRepository.findById(Id).orElse(null);

        if(existingCategory != null){
            existingCategory.setCategory(newCategoryData.getCategory());
        }
        return categoryRepository.save(existingCategory);
    }

    public void deleteViaId(Long Id) {
        categoryRepository.deleteById(Id);
    }
}
