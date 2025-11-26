package org.example.lab11.Service;


import lombok.AllArgsConstructor;
import org.example.lab11.Model.Category;
import org.example.lab11.Repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public List<Category> getAllCategory(){
        return categoryRepository.findAll();
    }

    public void addNewCategory(Category category){
        categoryRepository.save(category);
    }

    public boolean updateCategory(Integer id , Category category){
        Category oldCategory = categoryRepository.findCategoryById(id);
        if (oldCategory == null){
            return false;
        }
        oldCategory.setName(category.getName());
        categoryRepository.save(oldCategory);
        return true;
    }

    public boolean deleteCategory(Integer id){
        Category deleted = categoryRepository.findCategoryById(id);
        if (deleted == null){
            return false;
        }
        categoryRepository.delete(deleted);
        return true;
    }

    public Category findCategoriesByName(String name){
        return categoryRepository.findCategoriesByName(name);
    }
}
