# 🛒 E-Commerce Management System

A **modern, secure, and user-friendly** Java-based e-commerce management system built with Swing for managing products, customers, orders, and payments efficiently.

[![License: MIT](https://img.shields.io/badge/License-MIT-blue.svg)](https://opensource.org/licenses/MIT)  
[![Platform: Windows, macOS, Linux](https://img.shields.io/badge/Platform-Windows%20%7C%20macOS%20%7C%20Linux-green)](#installation)  
[![Java](https://img.shields.io/badge/Language-Java-orange.svg)](https://www.java.com/)  
[![IDE: NetBeans](https://img.shields.io/badge/IDE-NetBeans-yellow.svg)](https://netbeans.apache.org/)

---

## 📖 Table of Contents
- [🔹 Features](#-features)
- [🔹 Installation Guide](#-installation-guide)
- [🔹 Usage](#-usage)
- [🔹 Technical Highlights](#-technical-highlights)
- [🔹 Limitations](#-limitations)
- [🔹 How to Upload to GitHub](#-how-to-upload-to-github)
- [🔹 Contribution](#-contribution)
- [🔹 License](#-license)

---

## 🔹 Features
✅ **Product Management**: Add, update, delete, and search products with name, price, category, and stock.  
✅ **Customer Management**: Register, edit, and remove customer profiles with contact info and ID.  
✅ **Order Processing**: Manage customer orders, calculate totals, and handle status (Pending/Completed).  
✅ **Cart System**: Add items to cart, view, update, and checkout easily.  
✅ **Payment System**: Simulated payment gateway with order summary.  
✅ **Admin Login**: Secure login with username/password (Default: `adminEcom`, `Ecom123$`).  
✅ **Reports**: Generate daily sales and product stock reports.  
✅ **Cross-Platform**: Works smoothly on Windows, macOS, and Linux with NetBeans.  

---

## 🔹 Installation Guide

### 🖥 Windows Installation
1. **Install JDK & NetBeans**
   - Download JDK from [oracle.com](https://www.oracle.com/java/technologies/javase-downloads.html).
   - Install Apache NetBeans from [netbeans.apache.org](https://netbeans.apache.org/download/index.html).
2. **Open Project**
   - File > Open Project > Select the `ECommerceSystem` folder.
3. **Run**
   - Right-click project > Run (or press **Shift+F6**).

### 🍏 macOS Installation
1. **Install JDK & NetBeans**
   - Use the same JDK and NetBeans download links.
2. **Open & Run**
   - Follow the same steps as Windows.

### 🐧 Linux Installation
1. **Install JDK & NetBeans**
   - `sudo apt update && sudo apt install openjdk-11-jdk`
   - Download and install NetBeans manually.
2. **Open & Run**
   - Follow the same process as above.

---

## 🔹 Usage
1. **Login**: Use the default admin credentials to access the system.  
2. **Manage Products**: Add or edit items with name, price, and stock.  
3. **Manage Customers**: Register new customers or update existing profiles.  
4. **Handle Orders**: Create new orders, add products to the cart, and confirm checkout.  
5. **View Reports**: Check daily sales summaries and low-stock alerts.  

---

## 🔹 Technical Highlights
🔧 **Swing GUI**: Responsive graphical interface with modern colors (blue, white, and gold).  
🧩 **Modular Design**: Separate panels for Products, Customers, Orders, and Reports.  
🔒 **Input Validation**: Ensures valid email, numeric price, and positive stock.  
🧮 **In-Memory Data Handling**: Uses ArrayList for managing data collections (products, customers, orders).  
🧠 **Search & Filter**: Real-time search for products and customer data.

---

## 🔹 Limitations
- **No Database Storage**: Data resets when program closes (no persistence).  
- **Single Admin**: Only one admin account supported.  
- **Offline Only**: No network or payment API integration.  

---

## 🔹 How to Upload to GitHub
1. **Install Git**  
   - Download from [git-scm.com](https://git-scm.com/downloads).  
   - Configure Git:  
     ```
     git config --global user.name "Your Name"
     git config --global user.email "your@email.com"
     ```
2. **Initialize Git in NetBeans**  
   - Right-click project > **Team > Git > Initialize Repository**.  
   - Add files: **Git > Add** > Select all > OK.  
   - Commit: **Git > Commit** > Message “Initial commit” > Commit.  
3. **Create GitHub Repository**  
   - Go to [github.com](https://github.com), click **+ > New repository**.  
   - Name it **E-Commerce-Management-System**, keep empty, then create.  
4. **Push Project to GitHub**  
   - Right-click project > **Git > Remote > Push to Upstream**.  
   - Enter URL:  
     ```
     https://github.com/YOUR_USERNAME/E-Commerce-Management-System.git
     ```
   - Use your GitHub username and **Personal Access Token (PAT)** as password.  
   - (Generate PAT: GitHub → Settings → Developer settings → Personal access tokens → Generate new token → Select “repo” scope).  
   - Push changes and verify online.  
5. **Add README**  
   - Upload this file in the root of your repository.  

---

## 🔹 Contribution
Fork this repository, make improvements (like database integration or online payment), and submit pull requests.  
You can also open **Issues** to suggest features or report bugs. Let’s grow this project together! 🚀  

---

## 🔹 License
This project is licensed under the [MIT License](https://opensource.org/licenses/MIT).  

---

## 📌 Developed by: Priyanka Paul
**GitHub**: [@priyanka1144](https://github.com/priyanka1144)
