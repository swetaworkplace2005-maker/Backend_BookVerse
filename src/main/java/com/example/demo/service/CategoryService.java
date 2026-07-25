package com.example.demo.service;

import java.util.List;

import com.example.demo.model.Category;

public interface CategoryService {

	Category addCategory(Category category);
	
	List<Category> getAllCategories();
	
	Category getCategoryById(Long categoryId);
	
	Category updateCategory(Long categoryId, Category category);
	
	void deleteCategory(Long categoryId);
}
