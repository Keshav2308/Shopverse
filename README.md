Shopverse 🛒

Shopverse is a full-stack e-commerce application built using Spring Boot for the backend and React for the frontend.
It allows users to browse products, search items, view details, and manage products with image uploads.

Tech Stack

Backend

Java

Spring Boot

Spring Data JPA

H2 Database

REST APIs

Frontend

React

Axios

Bootstrap / CSS

✨ Features

Add new products

Update existing products

Delete products

Product search functionality

Upload and display product images

View product details

REST API integration between frontend and backend

📂 Project Structure
Shopverse
│
├── Frontend
│   └── React application
│
└── SpringBoot_Backend
    └── Spring Boot REST API
⚙️ Running the Project
1️⃣ Backend (Spring Boot)
cd SpringBoot_Backend
./mvnw spring-boot:run

Backend runs on:

http://localhost:8080
2️⃣ Frontend (React)
cd Frontend
npm install
npm start

Frontend runs on:

http://localhost:3000
📊 API Endpoints
Method	Endpoint	Description
GET	/api/products	Get all products
GET	/api/product/{id}	Get product by ID
POST	/api/product	Add new product
PUT	/api/product/{id}	Update product
DELETE	/api/product/{id}	Delete product
GET	/api/product/{id}/image	Get product image
📌 Future Improvements

Pagination

Product filtering by category

User authentication

Shopping cart & checkout

Cloud image storage

👨‍💻 Author

Keshav Kumar