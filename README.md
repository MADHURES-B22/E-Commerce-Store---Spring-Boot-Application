# 🛒 E-Commerce Store – Spring Boot Application
A full-stack e-commerce product management system built with **Spring Boot** and **MySQL**, providing robust REST APIs for handling product data, image uploads, search functionality, and database persistence. 
The project follows clean layered architecture and real-world backend development practices.


## 🚀 Features

- RESTful APIs for complete product CRUD operations  
- Keyword-based product search (name, brand, category, description)  
- Multipart image upload and retrieval for product images  
- Product availability and stock quantity management  
- Release date handling with structured data formatting  
- Clean layered architecture (Controller → Service → Repository)  
- MySQL database persistence using Spring Data JPA  


## 🏗️ Tech Stack

- Java  
- Spring Boot  
- Spring Data JPA  
- REST APIs  
- MySQL  
- Hibernate  

## 📂 Project Structure

com.loga.Ecommerce_Website
│
├── model → Product Entity
├── repo → JPA Repository Layer
├── service → Business Logic Layer
├── controller → REST API Layer


## 🔗 API Endpoints

| Method | Endpoint  			   		 | Description 		|
|--------|-------------------------------|------------------|
| GET    | /api/products 		   		 | Get all products |
| GET    | /api/product/{id}			 | Get product by ID|
| GET    | /api/product/{id}/image 		 | Get product image|
| GET    | /api/products/search?keyword= | Search products  |
| POST   | /api/product 				 | Add new product  |
| PUT    | /api/product/{id} 			 | Update product   |
| DELETE| /api/product/{id}	 	 		 | Delete product   |

## 🖼️ Image Upload

- Images are uploaded using **multipart/form-data**
- Stored as BLOB in database
- Retrieved through dedicated image API endpoint



## ⚙️ Setup & Run

1. Clone Repository
2. Configure Database
	 Update application.properties:
	 spring.datasource.url=jdbc:mysql://localhost:3306/ecommerce_db
	 spring.datasource.username=your_username
	 spring.datasource.password=your_password
	 spring.jpa.hibernate.ddl-auto=update
3. Run Application
     mvn spring-boot:run
     Server starts at:
     http://localhost:8080
4. Testing APIs
     You can test endpoints using:
     Postman
     Browser (for GET requests)
For POST/PUT requests, use:
	 multipart/form-data
	 with:
		product → JSON data
		imageFile → Image file

🎯 Project Highlights
Real-world REST API design
Efficient database handling with JPA
Image storage and retrieval integration
Clean and scalable backend architecture