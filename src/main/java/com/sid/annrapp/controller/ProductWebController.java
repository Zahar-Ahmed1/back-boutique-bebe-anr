package com.sid.annrapp.controller;

import com.sid.annrapp.model.Category;
import com.sid.annrapp.model.Product;
import com.sid.annrapp.repository.CategoryRepository;
import com.sid.annrapp.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.stream.Collectors;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/products")
public class ProductWebController {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    // Get all products
    @GetMapping
    public String getAllProducts(Model model) {
        List<Product> products = productRepository.findAll();
        model.addAttribute("products", products);
        return "product-list";
    }

    // Get product by ID
    @GetMapping("/{id}")
    public String getProductById(@PathVariable String id, Model model) {
        Optional<Product> product = productRepository.findById(id);
        if (product.isPresent()) {
            model.addAttribute("product", product.get());
            return "product-details";
        } else {
            return "redirect:/products";
        }
    }

    // Show form to create a new product
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("isNew", true);
        model.addAttribute("categories", categoryRepository.findAll());
        return "product-form";
    }

    // Create a new product
    @PostMapping
    public String createProduct(@ModelAttribute Product product, 
                               @RequestParam(required = false) String featuresText,
                               @RequestParam(required = false) String imagesText,
                               @RequestParam(required = false) String sizesText,
                               @RequestParam(required = false) String colorsText,
                               @RequestParam(required = false) String tagsText) {
        // Set creation and update dates
        if (product.getCreatedAt() == null) {
            product.setCreatedAt(new Date());
        }
        product.setUpdatedAt(new Date());

        // Process collections
        processCollections(product, featuresText, imagesText, sizesText, colorsText, tagsText);

        productRepository.save(product);
        return "redirect:/products";
    }

    // Show form to edit a product
    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable String id, Model model) {
        Optional<Product> product = productRepository.findById(id);
        if (product.isPresent()) {
            model.addAttribute("product", product.get());
            model.addAttribute("isNew", false);
            model.addAttribute("categories", categoryRepository.findAll());
            return "product-form";
        } else {
            return "redirect:/products";
        }
    }

    // Update a product
    @PostMapping("/{id}")
    public String updateProduct(@PathVariable String id, @ModelAttribute Product product,
                               @RequestParam(required = false) String featuresText,
                               @RequestParam(required = false) String imagesText,
                               @RequestParam(required = false) String sizesText,
                               @RequestParam(required = false) String colorsText,
                               @RequestParam(required = false) String tagsText) {
        if (!productRepository.existsById(id)) {
            return "redirect:/products";
        }

        product.setId(id);
        product.setUpdatedAt(new Date());

        // Process collections
        processCollections(product, featuresText, imagesText, sizesText, colorsText, tagsText);

        productRepository.save(product);
        return "redirect:/products/" + id;
    }

    // Helper method to process collection fields
    private void processCollections(Product product, String featuresText, String imagesText, 
                                   String sizesText, String colorsText, String tagsText) {
        // Process features (line by line)
        if (featuresText != null && !featuresText.trim().isEmpty()) {
            List<String> features = Arrays.asList(featuresText.split("\\r?\\n"))
                    .stream()
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .collect(Collectors.toList());
            product.setFeatures(features);
        }

        // Process additional images (line by line)
        if (imagesText != null && !imagesText.trim().isEmpty()) {
            List<String> images = Arrays.asList(imagesText.split("\\r?\\n"))
                    .stream()
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .collect(Collectors.toList());
            product.setImages(images);
        }

        // Process sizes (comma separated)
        if (sizesText != null && !sizesText.trim().isEmpty()) {
            List<String> sizes = Arrays.asList(sizesText.split(","))
                    .stream()
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .collect(Collectors.toList());
            product.setSizes(sizes);
        }

        // Process colors (comma separated)
        if (colorsText != null && !colorsText.trim().isEmpty()) {
            List<String> colors = Arrays.asList(colorsText.split(","))
                    .stream()
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .collect(Collectors.toList());
            product.setColors(colors);
        }

        // Process tags (comma separated)
        if (tagsText != null && !tagsText.trim().isEmpty()) {
            List<String> tags = Arrays.asList(tagsText.split(","))
                    .stream()
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .collect(Collectors.toList());
            product.setTags(tags);
        }
    }

    // Delete a product
    @GetMapping("/{id}/delete")
    public String deleteProduct(@PathVariable String id) {
        if (productRepository.existsById(id)) {
            productRepository.deleteById(id);
        }
        return "redirect:/products";
    }

    // Get products by category
    @GetMapping("/category/{category}")
    public String getProductsByCategory(@PathVariable String category, Model model) {
        List<Product> products = productRepository.findByCategory(category);
        model.addAttribute("products", products);
        model.addAttribute("filterType", "category");
        model.addAttribute("filterValue", category);
        return "product-list";
    }

    // Get products by categoryId
    @GetMapping("/categoryId/{categoryId}")
    public String getProductsByCategoryId(@PathVariable String categoryId, Model model) {
        List<Product> products = productRepository.findByCategoryId(categoryId);
        model.addAttribute("products", products);
        model.addAttribute("filterType", "categoryId");
        model.addAttribute("filterValue", categoryId);
        return "product-list";
    }

    // Get products by price less than or equal to
    @GetMapping("/price/{price}")
    public String getProductsByPriceLessThanEqual(@PathVariable Double price, Model model) {
        List<Product> products = productRepository.findByPriceLessThanEqual(price);
        model.addAttribute("products", products);
        model.addAttribute("filterType", "price");
        model.addAttribute("filterValue", price);
        return "product-list";
    }

    // Get products by brand
    @GetMapping("/brand/{brand}")
    public String getProductsByBrand(@PathVariable String brand, Model model) {
        List<Product> products = productRepository.findByBrand(brand);
        model.addAttribute("products", products);
        model.addAttribute("filterType", "brand");
        model.addAttribute("filterValue", brand);
        return "product-list";
    }
}
