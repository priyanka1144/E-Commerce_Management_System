# 🛒 E-commerce Management System

A **robust and intuitive** Java-based e-commerce management system developed using Swing, engineered for efficient management of customers, products, orders, and payments.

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
✅ **Customer Management**: Register and manage customer profiles with details including name, email, phone, and address.  
✅ **Product Management**: Add and review products with attributes such as name, price, stock quantity, and category.  
✅ **Order Processing**: Create orders by selecting customers and products, with real-time quantity validation and stock updates.  
✅ **Payment Handling**: Process payments using methods like Cash, Card, or UPI, with order status updates.  
✅ **Order Overview**: Display comprehensive order details, including customer information, dates, totals, and status.  
✅ **Cross-Platform Compatibility**: Operates seamlessly on Windows, macOS, and Linux with NetBeans IDE.  

---

## 🔹 Installation Guide

### 🖥 Windows Installation
1. **Install JDK & NetBeans**
   - Download JDK from [oracle.com](https://www.oracle.com/java/technologies/javase-downloads.html).
   - Install Apache NetBeans from [netbeans.apache.org](https://netbeans.apache.org/download/index.html).
2. **Open Project**
   - Navigate to File > Open Project and select the `ecommerce1` folder.
3. **Run**
   - Right-click the project in NetBeans and select Run (or press Shift+F6).

### 🍏 macOS Installation
1. **Install JDK & NetBeans**
   - Use the same JDK and NetBeans download links provided above.
2. **Open & Run**
   - Follow the same steps as for Windows.

### 🐧 Linux Installation
1. **Install JDK & NetBeans**
   - Execute: `sudo apt update && sudo apt install openjdk-11-jdk`
   - Download and install NetBeans manually from [netbeans.apache.org](https://netbeans.apache.org/download/index.html).
2. **Open & Run**
   - Follow the same steps as above.

---

## 🔹 Usage
1. **Launch Application**: Run the project to access the main interface.
2. **Customer Registration**: Enter customer details (e.g., name, email) and click "Register" to create a profile.
3. **Product Management**: Add new products or view the existing product catalog.
4. **Order Placement**: Select a customer, add products with specified quantities, and click "Finish Order" to complete.
5. **Payment Processing**: Input the order ID and payment method to finalize payments.
6. **Order Viewing**: Access a detailed overview of all orders, including customer names, dates, totals, and status.

---

## 🔹 Technical Highlights
🔧 **Swing-Based Interface**: Features a polished, user-friendly GUI with emoji-enhanced navigation buttons (e.g., 👤, 📦, 🛒).  
🔒 **Input Validation**: Ensures robust validation for product prices, stock levels, order quantities, and customer data.  
📋 **In-Memory Data Storage**: Utilizes `ArrayList` for efficient management of customers, products, orders, and payments.

---

## 🔹 Limitations
- **No Data Persistence**: Data is stored in memory and resets upon application closure (no database integration).  
- **Single-User Access**: Lacks support for multiple users or authentication mechanisms.  
- **Offline Operation**: No network connectivity or online payment processing capabilities.

---

## 🔹 How to Upload to GitHub
1. **Install Git**:
   - Download from [git-scm.com](https://git-scm.com/downloads) and configure:
     ```bash
     git config --global user.name "Priyanka Paul"
     
