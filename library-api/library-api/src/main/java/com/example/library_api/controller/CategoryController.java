package com.example.library_api.controller;

import com.example.library_api.model.Book;
import com.example.library_api.model.Category;
import com.example.library_api.service.BookService;
import com.example.library_api.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
    private CategoryService categoryService = new CategoryService();

    @Autowired
    CategoryController(CategoryService categoryService){
        this.categoryService = categoryService;
    }

    @GetMapping
    List<Category> getCategories() {
        return categoryService.getAllCategories();
    }

    @PostMapping
    Category createCategory(@RequestBody Category newCategory) {
        return categoryService.CreateCategory(newCategory);
    }

    @GetMapping("/{Id}")
    Optional<Category> getCategoryId(@PathVariable Long Id){
        return categoryService.getCategoryById(Id);
    }

    @PutMapping("/{Id}")
    Category updateCategory(@PathVariable Long Id, @RequestBody Category newCategoryData){
        return categoryService.UpdateCategory(Id,newCategoryData);
    }

    @DeleteMapping("/{Id}")
    void deleteCategory(@PathVariable Long Id) {
        categoryService.deleteViaId(Id);
    }
}
