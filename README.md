# UniMerch - Full-Stack University Club Merchandise & Event Management Platform

UniMerch is a comprehensive full-stack platform built with Java Spring Boot and React.js designed to manage university club merchandise sales, event registrations, and order pickups using a modern QR-code system.

## 🚀 Features

### **For Students**
*   **Merchandise Store**: Browse and purchase official club merchandise.
*   **Event Registration**: Register for upcoming club events, workshops, and activities.
*   **QR-Code Pickup**: Receive a unique QR code upon checkout to present at the pickup location for a seamless experience.
*   **Order History**: Track past and current orders.
*   **Real-time Stock**: See available sizes, colors, and stock counts.

### **For Club Admins**
*   **Dashboard**: View total revenue, completed orders, and pending pickups.
*   **Product Management**: Add, edit, or delete merchandise, including variant-level stock tracking (size/color).
*   **Order Fulfillment**: Scan or verify QR codes to mark orders as complete.
*   **Automated PDF Reports**: Download weekly or monthly PDF sales reports generated dynamically.

### **For University Admins**
*   **Global Analytics**: High-level overview of total users, active clubs, overall revenue, and total orders.
*   **Club Moderation**: Register new clubs, link them to specific admin accounts, or block/suspend inactive clubs.
*   **User Moderation**: View all student accounts and manage their access (Active/Blocked).
*   **Global Order View**: Access all orders placed across all clubs.

---

## 🛠️ Tech Stack

### **Frontend**
*   **React.js** (Functional Components, Hooks)
*   **React Router** for navigation
*   **Tailwind CSS** for responsive, modern styling
*   **Axios** for API communication
*   **Lucide React** for icons
*   **Context API** for global Auth and Cart state management

### **Backend**
*   **Java 17+** & **Spring Boot 3.x**
*   **MongoDB** (Spring Data MongoDB)
*   **Spring Security & JWT** for stateless authentication and Role-Based Access Control (RBAC).
*   **ZXing (Zebra Crossing)** for generating base64 QR codes.
*   **OpenPDF** for dynamic generation of sales report PDFs.
*   **Lombok** for boilerplate code reduction.

---

## 📂 Project Structure

### Backend (Spring Boot)
*   `controller/` - REST API Endpoints (Auth, Products, Orders, Cart, Events, Clubs, Admin).
*   `service/` - Core business logic (Stock deduction, Report generation).
*   `model/` - MongoDB Document entities (`User`, `Product`, `Order`, `Club`, `Cart`, `Event`).
*   `repository/` - Spring Data Mongo interfaces.
*   `security/` - JWT Filters, Providers, and Role mappings.
*   `dto/` - Data Transfer Objects for API requests/responses.
*   `exception/` - Global error handling (`@RestControllerAdvice`).

### Frontend (React)
*   `src/pages/`
    *   `public/` - Home, About, Contact, Merchandise, Events.
    *   `auth/` - Login, SignUp.
    *   `student/` - Dashboard, ProductDetail, Cart, OrderConfirmation, OrderHistory, Profile.
    *   `admin/` - ClubAdminDashboard, UniAdminDashboard.
*   `src/context/` - `AuthContext` (JWT session), `CartContext` (Cart state synced with DB).
*   `src/services/` - `api.js` (Centralized Axios interceptors).

---

## ⚙️ Running Locally

### Prerequisites
1.  **Java 17+** installed.
2.  **Node.js 18+** installed.
3.  **MongoDB** running locally on default port `27017` (Database: `unimerch`).

### Backend Setup
1.  Navigate to the backend folder.
2.  Update `src/main/resources/application.yml` with your JWT secret or leave defaults for local testing.
3.  Run the application:
    ```bash
    mvn spring-boot:run
    ```
    *The API will be available at `http://localhost:8080/api`*

### Frontend Setup
1.  Navigate to the frontend folder.
2.  Install dependencies:
    ```bash
    npm install
    ```
3.  Run the development server:
    ```bash
    npm start
    ```
    *The app will run at `http://localhost:3000`*

---

## 🔒 Default Roles & Setup

When creating an account via the frontend `/signup` page, you can choose your role.
*   **STUDENT**: Default role. Can buy products and register for events.
*   **CLUB_ADMIN**: Can manage club settings, products, and verify orders. *(Note: Must be linked to a Club by a Uni Admin).*
*   **UNIVERSITY_ADMIN**: Has global access to all analytics, clubs, and students.
