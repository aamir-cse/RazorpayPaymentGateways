# 💳 Spring Boot Razorpay Order Creation API

Spring Boot backend project that demonstrates how to integrate the Razorpay payment gateway to create payment orders using REST APIs.

---

## 🚀 Features

- Create payment orders using Razorpay API  
- Clean REST API implementation  
- Easy integration with frontend or mobile apps  
- Supports Razorpay test mode  

---

## 🛠️ Tech Stack

- Java  
- Spring Boot  
- REST APIs  
- Maven  
- Razorpay Java SDK  

---

## 📂 API Endpoint

| Method | Endpoint |
|--------|----------|
| POST | `http://localhost:8080/api/payments/create-order?amount=10000&currency=INR` |

---

## ⚙️ Setup & Installation

### 1. Clone the repository
    git clone https://github.com/your-username/your-repo-name.git

### 2. Navigate to the project folder
    cd your-repo-name
    
### 3. Add your Razorpay credentials in application.properties and run the application 
    razorpay.key=YOUR_KEY
    razorpay.secret=YOUR_SECRET
    
### 4. 🧪 Testing ( You can test the API using Postman or browser )
    POST http://localhost:8080/api/payments/create-order?amount=10000&currency=INR











