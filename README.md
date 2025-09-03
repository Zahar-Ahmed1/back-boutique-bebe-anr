# Product Management REST API

This is a REST API for managing products in the BabyAnnr application. The API provides endpoints for creating, reading, updating, and deleting products, as well as searching for products by various criteria.

## API Endpoints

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

## Getting Started

1. Clone the repository
2. Run the application using Maven: `./mvnw spring-boot:run`
3. Access the API at `http://localhost:8080/api/products`
4. Access the H2 database console at `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:annrdb`, Username: `sa`, Password: `password`)