package com.sid.annrapp.config;

import com.sid.annrapp.model.Category;
import com.sid.annrapp.model.Product;
import com.sid.annrapp.repository.CategoryRepository;
import com.sid.annrapp.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.Date;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public void run(String... args) throws Exception {
        // Initialize categories
        initializeCategories();

        // Check if product database is empty
        if (productRepository.count() == 0) {
            // Create sample product based on the template
            Product product = new Product();
            product.setId("7");
            product.setName("Gigoteuse 4 Saisons Premium");
            product.setCategory("Vêtements");
            product.setCategoryId("clothing");
            product.setAvailability("in_stock");
            product.setBadge("new");
            product.setPrice(49.99);
            product.setFeatures(Arrays.asList("4 saisons", "Tissu respirant", "Fermeture éclair", "Lavable machine"));
            product.setRating(4.9);
            product.setReviewCount(187);
            product.setDescription("Gigoteuse premium 4 saisons pour un sommeil confortable de votre bébé. Tissu respirant et fermeture éclair pratique.");
            product.setShortDescription("Gigoteuse premium 4 saisons");
            product.setImage("https://images.unsplash.com/photo-1556909114-f6e7ad7d3136?ixlib=rb-4.0.3&auto=format&fit=crop&w=2070&q=80");
            product.setImages(Arrays.asList("https://images.unsplash.com/photo-1556909114-f6e7ad7d3136?ixlib=rb-4.0.3&auto=format&fit=crop&w=2070&q=80"));
            product.setSizes(Arrays.asList("0-3M", "3-6M", "6-9M", "9-12M"));
            product.setColors(Arrays.asList("Bleu ciel", "Rose poudré", "Vert menthe"));
            product.setMaterial("Coton bio + mousse");
            product.setBrand("BabyAnnr");
            product.setAgeRange("0-12 mois");
            product.setTags(Arrays.asList("gigoteuse", "4 saisons", "premium", "sommeil"));
            product.setCreatedAt(new Date());
            product.setUpdatedAt(new Date());

            // Save the product
            productRepository.save(product);

            // Add a few more sample products
            Product product2 = new Product();
            product2.setId("1");
            product2.setName("Biberon Anti-Colique");
            product2.setCategory("Alimentation");
            product2.setCategoryId("feeding");
            product2.setAvailability("in_stock");
            product2.setBadge("popular");
            product2.setPrice(19.99);
            product2.setFeatures(Arrays.asList("Anti-colique", "Sans BPA", "Facile à nettoyer"));
            product2.setRating(4.7);
            product2.setReviewCount(320);
            product2.setDescription("Biberon anti-colique pour réduire les gaz et les coliques chez les bébés. Fabriqué sans BPA et facile à nettoyer.");
            product2.setShortDescription("Biberon anti-colique premium");
            product2.setImage("https://images.unsplash.com/photo-1544829885-75d2d2dae7e8?ixlib=rb-4.0.3&auto=format&fit=crop&w=2070&q=80");
            product2.setImages(Arrays.asList("https://images.unsplash.com/photo-1544829885-75d2d2dae7e8?ixlib=rb-4.0.3&auto=format&fit=crop&w=2070&q=80"));
            product2.setSizes(Arrays.asList("150ml", "250ml"));
            product2.setColors(Arrays.asList("Transparent", "Bleu", "Rose"));
            product2.setMaterial("Silicone médical");
            product2.setBrand("BabyAnnr");
            product2.setAgeRange("0-24 mois");
            product2.setTags(Arrays.asList("biberon", "anti-colique", "alimentation"));
            product2.setCreatedAt(new Date());
            product2.setUpdatedAt(new Date());

            productRepository.save(product2);

            System.out.println("Sample data initialized successfully!");
        }
    }

    private void initializeCategories() {
        // Check if categories are already initialized
        if (categoryRepository.count() == 0) {
            // Create sample categories based on existing product data
            Category clothing = new Category("clothing", "Vêtements");
            Category feeding = new Category("feeding", "Alimentation");
            Category toys = new Category("toys", "Jouets");
            Category hygiene = new Category("hygiene", "Hygiène");
            Category furniture = new Category("furniture", "Mobilier");
            Category accessories = new Category("accessories", "Accessoires");

            // Save all categories
            categoryRepository.saveAll(Arrays.asList(clothing, feeding, toys, hygiene, furniture, accessories));

            System.out.println("Sample categories initialized successfully!");
        }
    }
}
