# BabyAnnr Application

BabyAnnr est une application de gestion de produits pour bébés et de blog. L'application permet de créer, lire, mettre à jour et supprimer des produits et des articles de blog, ainsi que de rechercher des produits selon divers critères.

## Architecture de l'Application

L'application BabyAnnr est construite avec les technologies suivantes:

- **Spring Boot**: Framework Java pour créer des applications web
- **Spring Data JPA**: Pour la persistance des données
- **Thymeleaf**: Moteur de templates pour les pages web
- **H2 Database**: Base de données en mémoire pour le développement
- **Bootstrap**: Framework CSS pour le design responsive

### Structure du Projet

L'application suit une architecture MVC (Modèle-Vue-Contrôleur):

- **Modèles** (`model`): Définissent la structure des données
  - `Product.java`: Modèle pour les produits
  - `Blog.java`: Modèle pour les articles de blog
  - `Category.java`: Modèle pour les catégories de produits

- **Repositories** (`repository`): Interfaces pour l'accès aux données
  - `ProductRepository.java`: Gestion des produits
  - `BlogRepository.java`: Gestion des articles de blog
  - `CategoryRepository.java`: Gestion des catégories

- **Contrôleurs** (`controller`): Gèrent les requêtes HTTP
  - Contrôleurs API REST: `ProductController.java`, `BlogController.java`
  - Contrôleurs Web: `ProductWebController.java`, `BlogWebController.java`, `HomeController.java`

- **Vues** (`templates`): Pages HTML avec Thymeleaf
  - Pages produits: `product-list.html`, `product-details.html`, `product-form.html`
  - Pages blog: `blog-list.html`, `blog-details.html`, `blog-form.html`
  - Page d'accueil: `home.html`

## Comment Ajouter des Produits

### Via l'Interface Web

1. Accédez à la page des produits: `http://localhost:8080/products`
2. Cliquez sur le bouton "Add New Product"
3. Remplissez le formulaire avec les détails du produit:
   - ID et Nom (obligatoires)
   - Prix (obligatoire)
   - Catégorie
   - Marque
   - Disponibilité
   - Badge (ex: "new", "sale", "popular")
   - Description et description courte
   - URL de l'image principale
   - Caractéristiques (une par ligne)
   - URLs d'images additionnelles (une par ligne)
   - Tailles disponibles (séparées par des virgules)
   - Couleurs disponibles (séparées par des virgules)
   - Tags (séparés par des virgules)
   - Matériau
   - Tranche d'âge
   - Note et nombre d'avis
4. Cliquez sur "Create Product" pour sauvegarder

### Via l'API REST

Envoyez une requête POST à `/api/products` avec un objet JSON contenant les détails du produit:

```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{
    "id": "10",
    "name": "Nom du Produit",
    "category": "Catégorie",
    "categoryId": "category_id",
    "price": 29.99,
    "description": "Description du produit",
    "image": "https://example.com/image.jpg"
  }'
```

## Comment Ajouter des Articles de Blog

### Via l'Interface Web

1. Accédez à la page du blog: `http://localhost:8080/blogs`
2. Cliquez sur le bouton "Add New Blog"
3. Remplissez le formulaire avec les détails de l'article:
   - Titre (obligatoire)
   - Catégorie (obligatoire)
   - Auteur (obligatoire)
   - Date (ex: "15 Jan 2024")
   - Temps de lecture (ex: "8 min")
   - Extrait (court résumé)
   - Contenu (corps de l'article)
   - URL de l'image
   - Tags (séparés par des virgules)
4. Cliquez sur "Create Blog" pour sauvegarder

### Via l'API REST

Envoyez une requête POST à `/api/blogs` avec un objet JSON contenant les détails de l'article:

```bash
curl -X POST http://localhost:8080/api/blogs \
  -H "Content-Type: application/json" \
  -d '{
    "id": 4,
    "title": "Titre de l'Article",
    "excerpt": "Extrait de l'article",
    "content": "Contenu détaillé de l'article...",
    "image": "https://example.com/image.jpg",
    "category": "Catégorie",
    "date": "20 Jan 2024",
    "author": "Nom de l'Auteur",
    "readTime": "5 min",
    "tags": ["Tag1", "Tag2", "Tag3"]
  }'
```

## API REST Endpoints pour les Produits

### Get All Products
- **URL**: `/api/products`
- **Method**: GET
- **Description**: Retrieves all products
- **Response**: List of products with HTTP status 200 (OK)

### Get Product by ID
- **URL**: `/api/products/{id}`
- **Method**: GET
- **Description**: Retrieves a product by its ID
- **URL Parameters**: `id` - The ID of the product
- **Response**: Product with HTTP status 200 (OK) or 404 (Not Found) if the product doesn't exist

### Create Product
- **URL**: `/api/products`
- **Method**: POST
- **Description**: Creates a new product
- **Request Body**: Product object
- **Response**: Created product with HTTP status 201 (Created)

### Update Product
- **URL**: `/api/products/{id}`
- **Method**: PUT
- **Description**: Updates an existing product
- **URL Parameters**: `id` - The ID of the product to update
- **Request Body**: Updated product object
- **Response**: Updated product with HTTP status 200 (OK) or 404 (Not Found) if the product doesn't exist

### Delete Product
- **URL**: `/api/products/{id}`
- **Method**: DELETE
- **Description**: Deletes a product
- **URL Parameters**: `id` - The ID of the product to delete
- **Response**: HTTP status 204 (No Content) or 404 (Not Found) if the product doesn't exist

### Get Products by Category
- **URL**: `/api/products/category/{category}`
- **Method**: GET
- **Description**: Retrieves products by category
- **URL Parameters**: `category` - The category name
- **Response**: List of products with HTTP status 200 (OK)

### Get Products by Category ID
- **URL**: `/api/products/categoryId/{categoryId}`
- **Method**: GET
- **Description**: Retrieves products by category ID
- **URL Parameters**: `categoryId` - The category ID
- **Response**: List of products with HTTP status 200 (OK)

### Get Products by Price
- **URL**: `/api/products/price/{price}`
- **Method**: GET
- **Description**: Retrieves products with price less than or equal to the specified value
- **URL Parameters**: `price` - The maximum price
- **Response**: List of products with HTTP status 200 (OK)

### Get Products by Brand
- **URL**: `/api/products/brand/{brand}`
- **Method**: GET
- **Description**: Retrieves products by brand
- **URL Parameters**: `brand` - The brand name
- **Response**: List of products with HTTP status 200 (OK)

## Product Model

The product model includes the following fields:

```json
{
  "id": "7",
  "name": "Gigoteuse 4 Saisons Premium",
  "category": "Vêtements",
  "categoryId": "clothing",
  "availability": "in_stock",
  "badge": "new",
  "price": 49.99,
  "features": ["4 saisons", "Tissu respirant", "Fermeture éclair", "Lavable machine"],
  "rating": 4.9,
  "reviewCount": 187,
  "description": "Gigoteuse premium 4 saisons pour un sommeil confortable de votre bébé. Tissu respirant et fermeture éclair pratique.",
  "shortDescription": "Gigoteuse premium 4 saisons",
  "image": "https://images.unsplash.com/photo-1556909114-f6e7ad7d3136?ixlib=rb-4.0.3&auto=format&fit=crop&w=2070&q=80",
  "images": [
    "https://images.unsplash.com/photo-1556909114-f6e7ad7d3136?ixlib=rb-4.0.3&auto=format&fit=crop&w=2070&q=80"
  ],
  "sizes": ["0-3M", "3-6M", "6-9M", "9-12M"],
  "colors": ["Bleu ciel", "Rose poudré", "Vert menthe"],
  "material": "Coton bio + mousse",
  "brand": "BabyAnnr",
  "ageRange": "0-12 mois",
  "tags": ["gigoteuse", "4 saisons", "premium", "sommeil"],
  "createdAt": "2023-07-15T00:00:00.000Z",
  "updatedAt": "2024-01-15T00:00:00.000Z"
}
```

## API REST Endpoints pour les Blogs

### Get All Blogs
- **URL**: `/api/blogs`
- **Method**: GET
- **Description**: Récupère tous les articles de blog
- **Response**: Liste d'articles avec HTTP status 200 (OK)

### Get Blog by ID
- **URL**: `/api/blogs/{id}`
- **Method**: GET
- **Description**: Récupère un article de blog par son ID
- **URL Parameters**: `id` - L'ID de l'article
- **Response**: Article avec HTTP status 200 (OK) ou 404 (Not Found) si l'article n'existe pas

### Create Blog
- **URL**: `/api/blogs`
- **Method**: POST
- **Description**: Crée un nouvel article de blog
- **Request Body**: Objet Blog
- **Response**: Article créé avec HTTP status 201 (Created)

### Update Blog
- **URL**: `/api/blogs/{id}`
- **Method**: PUT
- **Description**: Met à jour un article existant
- **URL Parameters**: `id` - L'ID de l'article à mettre à jour
- **Request Body**: Objet Blog mis à jour
- **Response**: Article mis à jour avec HTTP status 200 (OK) ou 404 (Not Found) si l'article n'existe pas

### Delete Blog
- **URL**: `/api/blogs/{id}`
- **Method**: DELETE
- **Description**: Supprime un article
- **URL Parameters**: `id` - L'ID de l'article à supprimer
- **Response**: HTTP status 204 (No Content) ou 404 (Not Found) si l'article n'existe pas

### Get Blogs by Category
- **URL**: `/api/blogs/category/{category}`
- **Method**: GET
- **Description**: Récupère les articles par catégorie
- **URL Parameters**: `category` - Le nom de la catégorie
- **Response**: Liste d'articles avec HTTP status 200 (OK)

### Get Blogs by Author
- **URL**: `/api/blogs/author/{author}`
- **Method**: GET
- **Description**: Récupère les articles par auteur
- **URL Parameters**: `author` - Le nom de l'auteur
- **Response**: Liste d'articles avec HTTP status 200 (OK)

### Get Blogs by Title Keyword
- **URL**: `/api/blogs/search/{keyword}`
- **Method**: GET
- **Description**: Récupère les articles dont le titre contient le mot-clé
- **URL Parameters**: `keyword` - Le mot-clé à rechercher
- **Response**: Liste d'articles avec HTTP status 200 (OK)

### Get Blogs by Tag
- **URL**: `/api/blogs/tag/{tag}`
- **Method**: GET
- **Description**: Récupère les articles par tag
- **URL Parameters**: `tag` - Le tag à rechercher
- **Response**: Liste d'articles avec HTTP status 200 (OK)

## Modèle de Blog

Le modèle de blog inclut les champs suivants:

```json
{
  "id": 1,
  "title": "Les 10 étapes essentielles du développement de bébé",
  "excerpt": "Découvrez les étapes clés du développement de votre enfant de 0 à 2 ans et comment l'accompagner au mieux dans chaque phase.",
  "content": "Contenu détaillé de l'article sur le développement de bébé...",
  "image": "https://images.unsplash.com/photo-1544717297-fa95b6ee9643?w=800&h=600&fit=crop",
  "category": "Développement",
  "date": "15 Jan 2024",
  "author": "Dr. Marie Dubois",
  "readTime": "8 min",
  "tags": ["Bébé", "Développement", "Conseils"],
  "views": 1250,
  "likes": 89,
  "createdAt": "2024-01-15T00:00:00.000Z",
  "updatedAt": "2024-01-15T00:00:00.000Z"
}
```

## Démarrage Rapide

1. Clonez le dépôt
2. Exécutez l'application avec Maven: `./mvnw spring-boot:run`
3. Accédez à l'application web à `http://localhost:8080/`
4. Accédez à l'API REST à `http://localhost:8080/api/products` ou `http://localhost:8080/api/blogs`
5. Accédez à la console H2 à `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:annrdb`, Username: `sa`, Password: `password`)
