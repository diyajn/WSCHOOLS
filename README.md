# WSCHOOLS – Backend Integration for Contact Form

WSCHOOLS backend connects the **WSCHOOLS website contact form (HTML/CSS)** to a **Spring Boot + MySQL** system.  
It verifies users via **OTP-based email authentication using SendGrid**, stores enquiries in a **MySQL database**, and sends automated notifications.  
The backend is deployed on **Railway** for live production use.

---

## 📦 Purpose

This is not a standalone project — it’s a backend integration that powers the contact form of the WSCHOOLS website.  
It handles form submissions, email verification, and data storage securely and reliably.

---

## 🚀 Features

- Connects **WSCHOOLS frontend (HTML/CSS)** to backend APIs  
- Sends **OTP verification emails** via SendGrid  
- Stores verified contact form data in **MySQL**  
- Sends **admin notification emails**  
- RESTful API endpoints for data access  
- Deployed on **Railway** with environment variables  

---

## 🛠️ Tech Stack

| Layer       | Technology             |
|------------|------------------------|
| Frontend   | HTML, CSS (WSCHOOLS)   |
| Backend    | Spring Boot            |
| Database   | MySQL                  |
| Email API  | SendGrid               |
| Deployment | Railway                |
| Build Tool | Maven                  |

---

## 🔗 API Endpoints

| Method | Endpoint                  | Description                        |
|--------|---------------------------|------------------------------------|
| POST   | /api/contact/submit       | Save contact form data             |
| GET    | /api/contact/send-otp     | Send OTP to user email via SendGrid|
| POST   | /api/contact/verify-otp   | Verify OTP entered by user         |
| POST   | /api/contact/notify-admin | Notify admin via email             |
| GET    | /api/contact/enquiries    | Fetch all stored enquiries         |

---

## ✉️ SendGrid Setup (Steps)

1. Create a SendGrid account → [https://sendgrid.com](https://sendgrid.com)  
2. Generate an API Key  
3. Store the API Key securely in Railway's environment variables  
4. In your Spring Boot service layer:  
   - Use SendGrid’s Mail Send API to send OTP and notification emails  
   - Inject API Key via `application-prod.properties` using `@Value`  
   - Email logic lives in `SendGridService.java`  

---

## ☁️ Railway Setup (Steps)

1. Create a Railway account → [https://railway.app](https://railway.app)  
2. Connect your GitHub repo  
3. Add environment variables:  
   - `SENDGRID_API_KEY`  
   - `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`  
4. Railway auto-builds and deploys your Spring Boot app  
5. Use `application-prod.properties` for production config  
6. MySQL database is hosted via Railway’s built-in service  

---

## ⚙️ Run Locally

1. **Clone the repo**
   ```bash
   git clone https://github.com/yourusername/WSCHOOLS.git

2. **Configure Local Environment in `application-dev.properties`:**
   * MySQL credentials
   * SendGrid API Key
     
3. **Run the Application**
   ```bash
   mvn spring-boot:run
   ```
   
4. **Access Backend**
   ```bash
   http://localhost:8080
   ```

---

## 🎯 What You’ll Learn

* How to connect a static frontend to a backend
* How to send emails using SendGrid
* How to verify users via OTP
* How to deploy Spring Boot applications using Railway
* How to manage environment variables securely

---

## 👩‍💻 Author

**Diya Jain**
B.Tech CSE | Backend Developer

GitHub: [https://github.com/diyajn](https://github.com/diyajn)

---

⭐ **Star the repo if you found it helpful!**

✨ Thanks for checking out this integration — where clean frontend meets powerful backend, and every contact counts.

---

