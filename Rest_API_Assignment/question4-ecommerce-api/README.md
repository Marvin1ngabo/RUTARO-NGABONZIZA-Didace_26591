# Question 4 - E-Commerce Product API

## How to Run
- Ensure JDK 17+ and Maven are installed.
- In this folder, run: `mvn spring-boot:run`

## Endpoints
- GET `/api/products?page={page}&limit={limit}` — list with optional pagination
- GET `/api/products/{productId}` — get by id
- GET `/api/products/category/{category}` — filter by category
- GET `/api/products/brand/{brand}` — filter by brand
- GET `/api/products/search?keyword={keyword}` — search in name or description
- GET `/api/products/price-range?min={min}&max={max}` — filter by price range
- GET `/api/products/in-stock` — products with stockQuantity > 0
- POST `/api/products` — create product
- PUT `/api/products/{productId}` — update product
- PATCH `/api/products/{productId}/stock?quantity={quantity}` — update stock quantity
- DELETE `/api/products/{productId}` — delete product

## Testing Requirements
- Sample data includes 10 products with varied categories, brands, prices.
- Test all search and filter endpoints.
- Proper status codes used: 200, 201, 204, 404.

