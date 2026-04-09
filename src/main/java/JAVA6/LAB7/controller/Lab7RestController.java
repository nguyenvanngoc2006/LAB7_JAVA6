package JAVA6.LAB7.controller;

import JAVA6.LAB7.entity.Category;
import JAVA6.LAB7.entity.Product;
import JAVA6.LAB7.repository.CategoryRepository;
import JAVA6.LAB7.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin("*") // Cho phép VueJS gọi API
@RequestMapping("/rest")
public class Lab7RestController {

    @Autowired
    CategoryRepository categoryRepo;

    @Autowired
    ProductRepository productRepo;

    // --- API CATEGORY (BÀI 1) ---
    @GetMapping("/categories")
    public List<Category> getAllCategories() { return categoryRepo.findAll(); }

    @PostMapping("/categories")
    public Category createCategory(@RequestBody Category category) { return categoryRepo.save(category); }

    @PutMapping("/categories/{id}")
    public Category updateCategory(@PathVariable("id") Long id, @RequestBody Category category) {
        return categoryRepo.save(category);
    }

    @DeleteMapping("/categories/{id}")
    public void deleteCategory(@PathVariable("id") Long id) { categoryRepo.deleteById(id); }

    // --- API PRODUCT (BÀI 2) ---
    @GetMapping("/products")
    public List<Product> getAllProducts() { return productRepo.findAll(); }

    @PostMapping("/products")
    public Product createProduct(@RequestBody Product product) { return productRepo.save(product); }

    @PutMapping("/products/{id}")
    public Product updateProduct(@PathVariable("id") Long id, @RequestBody Product product) {
        return productRepo.save(product);
    }

    @DeleteMapping("/products/{id}")
    public void deleteProduct(@PathVariable("id") Long id) { productRepo.deleteById(id); }
}