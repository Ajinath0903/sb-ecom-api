package com.ecommerce.sb.project.ServiceImpl;

import com.ecommerce.sb.project.Exception.APICustomException;
import com.ecommerce.sb.project.Exception.ResourceNotFoundexception;
import com.ecommerce.sb.project.Model.Category;
import com.ecommerce.sb.project.Repository.CateroryRepository;
import com.ecommerce.sb.project.Service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryServiceImpl implements CategoryService {
    @Autowired
    private CateroryRepository createRepository;

    @Autowired
    private CateroryRepository cateroryRepository;

    private long nextId = 1;

    @Override
    public List<Category> getAllCategories() {

        List<Category> getAllCategory = createRepository.findAll();
        if (getAllCategory.isEmpty()) {
            throw new APICustomException("No Category create now..!!");
        }
        return getAllCategory;
    }

//    @Override
//    public Optional<Category> getCategoryById(Long categoryId) {
//        return createRepository.findById(categoryId);
//    }

    @Override
    public Category createCategory(Category category) {
        Category savedCategory = createRepository.findByCategoryName(category.getCategoryName());
        if (savedCategory != null) {
            throw new APICustomException("Category with the name " + category.getCategoryName() + " already exist..!!");
        }
        category.setId(nextId++);
        Category saveCategory = createRepository.save(category);

        return saveCategory;
    }

    @Override
    public String deleteCategory(long categoryId) {
        Optional<Category> categories = createRepository.findById(categoryId);
        Category category = categories.stream()
                .filter(ct -> ct.getId().equals(categoryId))
                .findFirst().orElseThrow(() -> new ResourceNotFoundexception("Category", "categoryId", categoryId));
        createRepository.delete(category);
        return "Category with id:" + categoryId + "deleted successfully..!!";
    }

    @Override
    public Category updateCategory(Category category, Long categoryId) {

        Optional<Category> updatedCategory = createRepository.findById(categoryId);
//        if (updatedCategory != null) {
//            throw new APICustomException("Category with the name " + category.getCategoryName() + " already exist..!!");
//        }
        if (updatedCategory.isPresent()) {
            Category existingCategory = updatedCategory.get();
            existingCategory.setCategoryName(category.getCategoryName());
           // existingCategory.setId(category.getId());
            Category savedUpdated = createRepository.save(existingCategory);
            return savedUpdated;
        } else {
            throw new ResourceNotFoundexception("Category", "categoryId", categoryId);
        }
    }

    @Override
    public Category getCategoryById(Long categoryId) {
           Optional<Category> categoryById = cateroryRepository.findById(categoryId);
          Category category = categoryById.stream().filter(id -> id.getId().equals(categoryId))
                   .findFirst().orElseThrow(()-> new ResourceNotFoundexception("Category", "categoryId", categoryId));
        return category;
    }

}
