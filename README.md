 Shop Inventory Management API

A RESTful backend API built with **Spring Boot** to help a small shop manage product categories, track inventory levels, log stock movements (IN/OUT), and calculate total stock value.

 Tech Stack

* Language:     Java 17+
* Framework:    Spring Boot (Spring Web, Spring Data JPA)
* Database:     PostgreSQL / MySQL (`inventory_db`)
* Utilities:    Lombok
* API Testing:  Postman

 Project Architecture

The project follows a clean, layered architecture:

Text
src/main/java/com/example/inventory/
├── controller/    REST API endpoints
├── service/       Business logic & @Transactional stock operations
├── repository/    Spring Data JPA & custom JPQL queries
├── entity/        Database models (Category, Product, StockMovement)
├── dto/           Request/Response Java records
└── exception/     Custom exceptions & global error handling


 Setup & Installation (Step-by-Step)

 1. Clone the Repository
    
bash
git clone <your-github-repo-url>
cd <your-project-folder>

 2. Configure the Database
    
Create a database named `inventory_db` in PostgreSQL or MySQL:
SQL
CREATE DATABASE inventory_db;

 4. Set Environment Variables
    
For security, the database password is read from an environment variable instead of being hardcoded in `application.properties`.

Set the `DB_PASSWORD` environment variable before running the app:

* Windows (Command Prompt):
  cmd
  set DB_PASSWORD=admin123
  ```
* Windows (PowerShell):
  ```powershell
  \$env:DB_PASSWORD="admin123"
  ```
  * Linux:
 bash
  export DB_PASSWORD=admin123
  ```
* IntelliJ IDEA:
  Go to
  Run > Edit Configurations > Environment variables  and add `DB_PASSWORD=admin123`.

*(Verify your `src/main/resources/application.properties` uses `${DB_PASSWORD}` for `spring.datasource.password`.)*

 4. Run the Application
Run the project from IntelliJ IDEA or using the terminal:
`bash
./mvnw spring-boot:run
```
The API will start on `http://localhost:8080`.

 API Endpoints

 Categories

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/api/categories` | Create a new product category |
| `GET` | `/api/categories` | Get all categories |

 Products

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/api/products` | Add a new product (unique SKU required) |
| `GET` | `/api/products?page=0&size=5&sort=name,asc` | Get paginated & sorted product list |
| `GET` | `/api/products/{id}` | Get product details by ID |
| `PUT` | `/api/products/{id}` | Update product name, price, and minStock |
| `DELETE` | `/api/products/{id}` | Delete a product |
| `GET` | `/api/products/search?name=pen` | Search products by name (case-insensitive) |
| `GET` | `/api/products/low-stock` | List products where `quantity < minStock` |

 Stock Movements

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/api/products/{id}/stock-in` | Add stock (`{"quantity": 10, "note": "Restock"}`) |
| `POST` | `/api/products/{id}/stock-out` | Remove stock (`{"quantity": 2, "note": "Sold"}`) |
| `GET` | `/api/products/{id}/movements` | View stock history for a product (newest first) |

 Reports (Bonus)

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/api/reports/stock-value` | Calculate total monetary value of all stock (`price × quantity`) |

---

 Testing with Postman

A complete **Postman Collection** containing all API endpoints and sample payloads is included in the repository folder. 
1. Open Postman and click Import.
2. Select the collection JSON file from the repository.
3. Ensure the server is running on `http://localhost:8080` and test the endpoints.

