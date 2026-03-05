package com.ecommerce.sb.project.Controller;

import com.ecommerce.sb.project.Model.Category;
import com.ecommerce.sb.project.Service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @GetMapping("/echo")
    public ResponseEntity<String> echoMessage(@RequestParam(name = "message") String message) {
        return new ResponseEntity<>("Echoed Message" + message, HttpStatus.OK);
    }

    private List<Category> categories = new ArrayList<>();

    @GetMapping("public/categories")
    private ResponseEntity<List<Category>> getCategories() {
        categories = categoryService.getAllCategories();
        return new ResponseEntity<>(categories, HttpStatus.OK);
    }

    @GetMapping("public/categories/{categoryId}")
    private Category getCategory(@PathVariable Long categoryId) {

        Category category = categoryService.getCategoryById(categoryId);

        return category;
    }

    @PostMapping("public/categories")
    public ResponseEntity<Category> createCategory(@RequestBody Category category){
       Category addCategory = categoryService.createCategory(category);
        return new ResponseEntity(addCategory, HttpStatus.CREATED);
    }

    @DeleteMapping("public/categories/{categoryId}")
    public ResponseEntity<String> deleteCategory(@PathVariable long categoryId) {
        String status = categoryService.deleteCategory(categoryId);
        return new ResponseEntity<>(status, HttpStatus.OK);
    }

    @PutMapping("public/categories/{categoryId}")
    public ResponseEntity<String> updateCategory(@Valid @RequestBody Category category, @PathVariable Long categoryId) {
        Category categoryResponce = categoryService.updateCategory(category, categoryId);
        return new ResponseEntity<>("Category updated Successfully..!!", HttpStatus.OK);
    }
}
