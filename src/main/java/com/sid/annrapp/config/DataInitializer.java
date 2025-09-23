package com.sid.annrapp.config;

import com.sid.annrapp.model.Blog;
import com.sid.annrapp.model.Category;
import com.sid.annrapp.model.Product;
import com.sid.annrapp.repository.BlogRepository;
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

    @Autowired
    private BlogRepository blogRepository;

    @Override
    public void run(String... args) throws Exception {
        // Initialize categories
        initializeCategories();

        // Initialize blogs
        initializeBlogs();

        // Check if product database is empty
        if (productRepository.count() == 0) {
            // Create sample product based on the template
            Product product = new Product();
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

            // Add a few more sample products
            Product product6 = new Product();
            product6.setName("Biberon Anti-Colique");
            product6.setCategory("Alimentation");
            product6.setCategoryId("feeding");
            product6.setAvailability("in_stock");
            product6.setBadge("bestseller");
            product6.setPrice(19.99);
            product6.setFeatures(Arrays.asList("Anti-colique", "Sans BPA", "Facile à nettoyer"));
            product6.setRating(4.7);
            product6.setReviewCount(320);
            product6.setDescription("Biberon anti-colique pour réduire les gaz et les coliques chez les bébés. Fabriqué sans BPA et facile à nettoyer.");
            product6.setShortDescription("Biberon anti-colique premium");
            product6.setImage("https://images.unsplash.com/photo-1544829885-75d2d2dae7e8?ixlib=rb-4.0.3&auto=format&fit=crop&w=2070&q=80");
            product6.setImages(Arrays.asList("https://images.unsplash.com/photo-1544829885-75d2d2dae7e8?ixlib=rb-4.0.3&auto=format&fit=crop&w=2070&q=80"));
            product6.setSizes(Arrays.asList("150ml", "250ml"));
            product6.setColors(Arrays.asList("Transparent", "Bleu", "Rose"));
            product6.setMaterial("Silicone médical");
            product6.setBrand("BabyAnnr");
            product6.setAgeRange("0-24 mois");
            product6.setTags(Arrays.asList("biberon", "anti-colique", "alimentation"));
            product6.setCreatedAt(new Date());
            product6.setUpdatedAt(new Date());

            productRepository.save(product6);


            // Add a few more sample products
            Product product3 = new Product();
            product3.setName("Biberon Anti-Colique");
            product3.setCategory("Alimentation");
            product3.setCategoryId("feeding");
            product3.setAvailability("in_stock");
            product3.setBadge("sale");
            product3.setPrice(19.99);
            product3.setFeatures(Arrays.asList("Anti-colique", "Sans BPA", "Facile à nettoyer"));
            product3.setRating(4.7);
            product3.setReviewCount(320);
            product3.setDescription("Biberon anti-colique pour réduire les gaz et les coliques chez les bébés. Fabriqué sans BPA et facile à nettoyer.");
            product3.setShortDescription("Biberon anti-colique premium");
            product3.setImage("https://images.unsplash.com/photo-1544829885-75d2d2dae7e8?ixlib=rb-4.0.3&auto=format&fit=crop&w=2070&q=80");
            product3.setImages(Arrays.asList("https://images.unsplash.com/photo-1544829885-75d2d2dae7e8?ixlib=rb-4.0.3&auto=format&fit=crop&w=2070&q=80"));
            product3.setSizes(Arrays.asList("150ml", "250ml"));
            product3.setColors(Arrays.asList("Transparent", "Bleu", "Rose"));
            product3.setMaterial("Silicone médical");
            product3.setBrand("BabyAnnr");
            product3.setAgeRange("0-24 mois");
            product3.setTags(Arrays.asList("biberon", "anti-colique", "alimentation"));
            product3.setCreatedAt(new Date());
            product3.setUpdatedAt(new Date());

            productRepository.save(product3);


            Product product4 = new Product();
            product4.setName("Gigoteuse 4 Saisons Premium");
            product4.setCategory("Vêtements");
            product4.setCategoryId("clothing");
            product4.setAvailability("in_stock");
            product4.setBadge("new");
            product4.setPrice(49.99);
            product4.setFeatures(Arrays.asList("4 saisons", "Tissu respirant", "Fermeture éclair", "Lavable machine"));
            product4.setRating(4.9);
            product4.setReviewCount(187);
            product4.setDescription("Gigoteuse premium 4 saisons pour un sommeil confortable de votre bébé. Tissu respirant et fermeture éclair pratique.");
            product4.setShortDescription("Gigoteuse premium 4 saisons");
            product4.setImage("https://images.unsplash.com/photo-1556909114-f6e7ad7d3136?ixlib=rb-4.0.3&auto=format&fit=crop&w=2070&q=80");
            product4.setImages(Arrays.asList("https://images.unsplash.com/photo-1556909114-f6e7ad7d3136?ixlib=rb-4.0.3&auto=format&fit=crop&w=2070&q=80"));
            product4.setSizes(Arrays.asList("0-3M", "3-6M", "6-9M", "9-12M"));
            product4.setColors(Arrays.asList("Bleu ciel", "Rose poudré", "Vert menthe"));
            product4.setMaterial("Coton bio + mousse");
            product4.setBrand("BabyAnnr");
            product4.setAgeRange("0-12 mois");
            product4.setTags(Arrays.asList("gigoteuse", "4 saisons", "premium", "sommeil"));
            product4.setCreatedAt(new Date());
            product4.setUpdatedAt(new Date());

            // Save the product
            productRepository.save(product4);

            // Add a few more sample products
            Product product5 = new Product();
            product5.setName("Biberon Anti-Colique");
            product5.setCategory("Alimentation");
            product5.setCategoryId("feeding");
            product5.setAvailability("in_stock");
            product5.setBadge("trending");
            product5.setPrice(19.99);
            product5.setFeatures(Arrays.asList("Anti-colique", "Sans BPA", "Facile à nettoyer"));
            product5.setRating(4.7);
            product5.setReviewCount(320);
            product5.setDescription("Biberon anti-colique pour réduire les gaz et les coliques chez les bébés. Fabriqué sans BPA et facile à nettoyer.");
            product5.setShortDescription("Biberon anti-colique premium");
            product5.setImage("https://images.unsplash.com/photo-1544829885-75d2d2dae7e8?ixlib=rb-4.0.3&auto=format&fit=crop&w=2070&q=80");
            product5.setImages(Arrays.asList("https://images.unsplash.com/photo-1544829885-75d2d2dae7e8?ixlib=rb-4.0.3&auto=format&fit=crop&w=2070&q=80"));
            product5.setSizes(Arrays.asList("150ml", "250ml"));
            product5.setColors(Arrays.asList("Transparent", "Bleu", "Rose"));
            product5.setMaterial("Silicone médical");
            product5.setBrand("BabyAnnr");
            product5.setAgeRange("0-24 mois");
            product5.setTags(Arrays.asList("biberon", "anti-colique", "alimentation"));
            product5.setCreatedAt(new Date());
            product5.setUpdatedAt(new Date());

            productRepository.save(product5);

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

    private void initializeBlogs() {
        // Check if blog database is empty
        if (blogRepository.count() == 0) {
            // Create sample blog based on the template
            Blog blog = new Blog();
            blog.setTitle("Les 10 étapes essentielles du développement de bébé");
            blog.setExcerpt("Découvrez les étapes clés du développement de votre enfant de 0 à 2 ans et comment l'accompagner au mieux dans chaque phase.");
            blog.setContent("Contenu détaillé de l'article sur le développement de bébé...");
            blog.setImage("https://images.unsplash.com/photo-1544717297-fa95b6ee9643?w=800&h=600&fit=crop");
            blog.setCategory("Développement");
            blog.setDate("15 Jan 2024");
            blog.setAuthor("Dr. Marie Dubois");
            blog.setReadTime("8 min");
            blog.setTags(Arrays.asList("Bébé", "Développement", "Conseils"));
            blog.setViews(1250);
            blog.setLikes(89);
            blog.setCreatedAt(new Date());
            blog.setUpdatedAt(new Date());

            // Save the blog
            blogRepository.save(blog);

            // Add a few more sample blogs
            Blog blog2 = new Blog();
            blog2.setTitle("Comment choisir les meilleurs jouets éducatifs pour votre enfant");
            blog2.setExcerpt("Guide complet pour sélectionner des jouets qui stimulent le développement cognitif et moteur de votre enfant selon son âge.");
            blog2.setContent("Contenu détaillé sur le choix des jouets éducatifs...");
            blog2.setImage("https://images.unsplash.com/photo-1515488042361-ee00e0ddd4e4?w=800&h=600&fit=crop");
            blog2.setCategory("Jouets");
            blog2.setDate("10 Jan 2024");
            blog2.setAuthor("Sophie Martin");
            blog2.setReadTime("6 min");
            blog2.setTags(Arrays.asList("Jouets", "Éducation", "Développement"));
            blog2.setViews(980);
            blog2.setLikes(65);
            blog2.setCreatedAt(new Date());
            blog2.setUpdatedAt(new Date());

            blogRepository.save(blog2);

            Blog blog3 = new Blog();
            blog3.setTitle("Alimentation de bébé : guide complet de la diversification alimentaire");
            blog3.setExcerpt("Tout ce que vous devez savoir pour introduire les aliments solides dans le régime de votre bébé en toute sécurité.");
            blog3.setContent("Contenu détaillé sur la diversification alimentaire...");
            blog3.setImage("https://images.unsplash.com/photo-1594614271360-0ed9a570ae15?w=800&h=600&fit=crop");
            blog3.setCategory("Alimentation");
            blog3.setDate("5 Jan 2024");
            blog3.setAuthor("Dr. Thomas Petit");
            blog3.setReadTime("10 min");
            blog3.setTags(Arrays.asList("Alimentation", "Diversification", "Nutrition"));
            blog3.setViews(1500);
            blog3.setLikes(120);
            blog3.setCreatedAt(new Date());
            blog3.setUpdatedAt(new Date());

            blogRepository.save(blog3);

            System.out.println("Sample blogs initialized successfully!");
        }
    }
}
