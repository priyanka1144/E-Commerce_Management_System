/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.priyanka.ecommerce1;

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/**
 * @author Priyanka Paul
 */
public class Ecommerce1 {
  
    private static List<Customer> customers = new ArrayList<>();
    private static List<Product> products = new ArrayList<>();
    private static List<Order> orders = new ArrayList<>();
    private static List<Payment> payments = new ArrayList<>();
    private static int orderIdCounter = 1;
    private static int customerIdCounter = 1;
    private static int productIdCounter = 1;
    private static int paymentIdCounter = 1;

   
    static class Customer {
        int id;
        String name, email, phone, address;

        Customer(String name, String email, String phone, String address) {
            this.id = customerIdCounter++;
            this.name = name;
            this.email = email;
            this.phone = phone;
            this.address = address;
        }
    }

    static class Product {
        int id;
        String name, category;
        double price;
        int stock;

        Product(String name, double price, int stock, String category) {
            this.id = productIdCounter++;
            this.name = name;
            this.price = price;
            this.stock = stock;
            this.category = category;
        }
    }

    static class OrderItem {
        int productId, quantity;
        double price;

        OrderItem(int productId, int quantity, double price) {
            this.productId = productId;
            this.quantity = quantity;
            this.price = price;
        }
    }

    static class Order {
        int id, customerId;
        Date orderDate;
        double totalAmount;
        String status;
        List<OrderItem> items;

        Order(int customerId) {
            this.id = orderIdCounter++;
            this.customerId = customerId;
            this.orderDate = new Date();
            this.totalAmount = 0;
            this.status = "Pending";
            this.items = new ArrayList<>();
        }
    }

    static class Payment {
        int id, orderId;
        double amount;
        String method;
        Date paymentDate;

        Payment(int orderId, double amount, String method) {
            this.id = paymentIdCounter++;
            this.orderId = orderId;
            this.amount = amount;
            this.method = method;
            this.paymentDate = new Date();
        }
    }


    static class MainFrame extends JFrame implements ActionListener {
        private JButton btnCustomerReg, btnProductMgmt, btnPlaceOrder, btnGeneratePayment, btnViewOrders, btnExit;

        MainFrame() {
            setTitle("Ecommerce Management System");
            setSize(400, 300);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLocationRelativeTo(null);

            JPanel panel = new JPanel(new GridLayout(6, 1, 10, 10));
            panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

            btnCustomerReg = new JButton("👤 Customer Registration");
            btnProductMgmt = new JButton("📦 Product Management");
            btnPlaceOrder = new JButton("🛒 Place Order");
            btnGeneratePayment = new JButton("💳 Generate Payment");
            btnViewOrders = new JButton("📊 View Orders");
            btnExit = new JButton("❌ Exit");

            btnCustomerReg.addActionListener(this);
            btnProductMgmt.addActionListener(this);
            btnPlaceOrder.addActionListener(this);
            btnGeneratePayment.addActionListener(this);
            btnViewOrders.addActionListener(this);
            btnExit.addActionListener(this);

            panel.add(btnCustomerReg);
            panel.add(btnProductMgmt);
            panel.add(btnPlaceOrder);
            panel.add(btnGeneratePayment);
            panel.add(btnViewOrders);
            panel.add(btnExit);

            add(panel);
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == btnCustomerReg) {
                new CustomerRegistrationDialog(this).setVisible(true);
            } else if (e.getSource() == btnProductMgmt) {
                new ProductManagementDialog(this).setVisible(true);
            } else if (e.getSource() == btnPlaceOrder) {
                new PlaceOrderDialog(this).setVisible(true);
            } else if (e.getSource() == btnGeneratePayment) {
                new GeneratePaymentDialog(this).setVisible(true);
            } else if (e.getSource() == btnViewOrders) {
                new ViewOrdersDialog(this).setVisible(true);
            } else if (e.getSource() == btnExit) {
                System.exit(0);
            }
        }
    }

   
    static class CustomerRegistrationDialog extends JDialog implements ActionListener {
        private JTextField txtName, txtEmail, txtPhone, txtAddress;
        private JButton btnRegister, btnCancel;

        CustomerRegistrationDialog(Frame parent) {
            super(parent, "Customer Registration", true);
            setSize(300, 250);
            setLocationRelativeTo(parent);

            JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
            panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

            panel.add(new JLabel("Name:"));
            txtName = new JTextField();
            panel.add(txtName);

            panel.add(new JLabel("Email:"));
            txtEmail = new JTextField();
            panel.add(txtEmail);

            panel.add(new JLabel("Phone:"));
            txtPhone = new JTextField();
            panel.add(txtPhone);

            panel.add(new JLabel("Address:"));
            txtAddress = new JTextField();
            panel.add(txtAddress);

            btnRegister = new JButton("Register");
            btnCancel = new JButton("Cancel");
            btnRegister.addActionListener(this);
            btnCancel.addActionListener(this);

            JPanel btnPanel = new JPanel();
            btnPanel.add(btnRegister);
            btnPanel.add(btnCancel);

            add(panel, BorderLayout.CENTER);
            add(btnPanel, BorderLayout.SOUTH);
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == btnRegister) {
                try {
                    String name = txtName.getText();
                    String email = txtEmail.getText();
                    String phone = txtPhone.getText();
                    String address = txtAddress.getText();
                    if (name.isEmpty() || email.isEmpty()) {
                        throw new IllegalArgumentException("Name and Email are required!");
                    }
                    customers.add(new Customer(name, email, phone, address));
                    JOptionPane.showMessageDialog(this, "✅ Customer registered successfully!");
                    dispose();
                } catch (IllegalArgumentException ex) {
                    JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            } else if (e.getSource() == btnCancel) {
                dispose();
            }
        }
    }

   
    static class ProductManagementDialog extends JDialog implements ActionListener {
        private JButton btnAddProduct, btnViewProducts, btnClose;
        private JTextField txtName, txtPrice, txtStock, txtCategory;

        ProductManagementDialog(Frame parent) {
            super(parent, "Product Management", true);
            setSize(400, 300);
            setLocationRelativeTo(parent);

            JPanel panel = new JPanel(new GridLayout(3, 1, 10, 10));
            panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

            btnAddProduct = new JButton("➕ Add Product");
            btnViewProducts = new JButton("👀 View Products");
            btnClose = new JButton("Close");

            btnAddProduct.addActionListener(this);
            btnViewProducts.addActionListener(this);
            btnClose.addActionListener(this);

            panel.add(btnAddProduct);
            panel.add(btnViewProducts);
            panel.add(btnClose);

            add(panel);
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == btnAddProduct) {
                showAddProductDialog();
            } else if (e.getSource() == btnViewProducts) {
                showViewProductsDialog();
            } else if (e.getSource() == btnClose) {
                dispose();
            }
        }

        private void showAddProductDialog() {
            JDialog addDialog = new JDialog(this, "Add Product", true);
            addDialog.setSize(300, 250);
            addDialog.setLocationRelativeTo(this);

            JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
            panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

            panel.add(new JLabel("Name:"));
            txtName = new JTextField();
            panel.add(txtName);

            panel.add(new JLabel("Price:"));
            txtPrice = new JTextField();
            panel.add(txtPrice);

            panel.add(new JLabel("Stock:"));
            txtStock = new JTextField();
            panel.add(txtStock);

            panel.add(new JLabel("Category:"));
            txtCategory = new JTextField();
            panel.add(txtCategory);

            JButton btnSave = new JButton("Save");
            JButton btnCancel = new JButton("Cancel");
            btnSave.addActionListener(ev -> addProduct());
            btnCancel.addActionListener(ev -> addDialog.dispose());

            JPanel btnPanel = new JPanel();
            btnPanel.add(btnSave);
            btnPanel.add(btnCancel);

            addDialog.add(panel, BorderLayout.CENTER);
            addDialog.add(btnPanel, BorderLayout.SOUTH);
            addDialog.setVisible(true);
        }

        private void addProduct() {
            try {
                String name = txtName.getText();
                if (name.isEmpty()) {
                    throw new IllegalArgumentException("Product name is required!");
                }
                double price;
                try {
                    price = Double.parseDouble(txtPrice.getText());
                } catch (NumberFormatException ex) {
                    throw new IllegalArgumentException("Invalid price format!");
                }
                if (price < 0) {
                    throw new IllegalArgumentException("Price cannot be negative!");
                }
                int stock;
                try {
                    stock = Integer.parseInt(txtStock.getText());
                } catch (NumberFormatException ex) {
                    throw new IllegalArgumentException("Invalid stock format!");
                }
                if (stock < 0) {
                    throw new IllegalArgumentException("Stock cannot be negative!");
                }
                String category = txtCategory.getText();
                products.add(new Product(name, price, stock, category));
                JOptionPane.showMessageDialog(this, "✅ Product added successfully!");
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        private void showViewProductsDialog() {
            JDialog viewDialog = new JDialog(this, "View Products", true);
            viewDialog.setSize(600, 400);
            viewDialog.setLocationRelativeTo(this);

            DefaultTableModel model = new DefaultTableModel(new String[]{"ID", "Name", "Price", "Stock", "Category"}, 0);
            JTable table = new JTable(model);
            JScrollPane scrollPane = new JScrollPane(table);

            for (Product p : products) {
                model.addRow(new Object[]{p.id, p.name, p.price, p.stock, p.category});
            }

            viewDialog.add(scrollPane);
            viewDialog.setVisible(true);
        }
    }

   
    static class PlaceOrderDialog extends JDialog implements ActionListener {
        private JTextField txtCustomerId, txtProductId, txtQuantity;
        private JButton btnAddItem, btnFinishOrder, btnCancel;
        private DefaultTableModel cartModel;
        private Order currentOrder;
        private double totalAmount = 0;

        PlaceOrderDialog(Frame parent) {
            super(parent, "Place Order", true);
            setSize(500, 400);
            setLocationRelativeTo(parent);

            JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10));
            inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

            inputPanel.add(new JLabel("Customer ID:"));
            txtCustomerId = new JTextField();
            inputPanel.add(txtCustomerId);

            inputPanel.add(new JLabel("Product ID:"));
            txtProductId = new JTextField();
            inputPanel.add(txtProductId);

            inputPanel.add(new JLabel("Quantity:"));
            txtQuantity = new JTextField();
            inputPanel.add(txtQuantity);

            btnAddItem = new JButton("Add Item");
            btnAddItem.addActionListener(this);

            inputPanel.add(btnAddItem);

            cartModel = new DefaultTableModel(new String[]{"Product ID", "Quantity", "Price", "Subtotal"}, 0);
            JTable cartTable = new JTable(cartModel);
            JScrollPane scrollPane = new JScrollPane(cartTable);

            btnFinishOrder = new JButton("Finish Order");
            btnCancel = new JButton("Cancel");
            btnFinishOrder.addActionListener(this);
            btnCancel.addActionListener(this);

            JPanel btnPanel = new JPanel();
            btnPanel.add(btnFinishOrder);
            btnPanel.add(btnCancel);

            add(inputPanel, BorderLayout.NORTH);
            add(scrollPane, BorderLayout.CENTER);
            add(btnPanel, BorderLayout.SOUTH);
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == btnAddItem) {
                addItemToCart();
            } else if (e.getSource() == btnFinishOrder) {
                finishOrder();
            } else if (e.getSource() == btnCancel) {
                dispose();
            }
        }

        private void addItemToCart() {
            try {
                if (currentOrder == null) {
                    int customerId;
                    try {
                        customerId = Integer.parseInt(txtCustomerId.getText());
                    } catch (NumberFormatException ex) {
                        throw new IllegalArgumentException("Invalid customer ID format!");
                    }
                    if (customers.stream().noneMatch(c -> c.id == customerId)) {
                        throw new IllegalArgumentException("Invalid customer ID!");
                    }
                    currentOrder = new Order(customerId);
                    orders.add(currentOrder);
                }

                int productId;
                try {
                    productId = Integer.parseInt(txtProductId.getText());
                } catch (NumberFormatException ex) {
                    throw new IllegalArgumentException("Invalid product ID format!");
                }
                int quantity;
                try {
                    quantity = Integer.parseInt(txtQuantity.getText());
                } catch (NumberFormatException ex) {
                    throw new IllegalArgumentException("Invalid quantity format!");
                }

                Product product = products.stream().filter(p -> p.id == productId).findFirst().orElse(null);
                if (product == null || product.stock < quantity) {
                    throw new IllegalArgumentException("Invalid product or insufficient stock!");
                }

                double subtotal = product.price * quantity;
                totalAmount += subtotal;
                currentOrder.items.add(new OrderItem(productId, quantity, product.price));
                product.stock -= quantity;

                cartModel.addRow(new Object[]{productId, quantity, product.price, subtotal});
                JOptionPane.showMessageDialog(this, "✅ Item added!");
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        private void finishOrder() {
            if (currentOrder != null) {
                currentOrder.totalAmount = totalAmount;
                JOptionPane.showMessageDialog(this, String.format("✅ Order #%d placed! Total: ₹%.2f", currentOrder.id, totalAmount));
                dispose();
            }
        }
    }

    
    static class GeneratePaymentDialog extends JDialog implements ActionListener {
        private JTextField txtOrderId, txtMethod;
        private JButton btnPay, btnCancel;

        GeneratePaymentDialog(Frame parent) {
            super(parent, "Generate Payment", true);
            setSize(300, 200);
            setLocationRelativeTo(parent);

            JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
            panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

            panel.add(new JLabel("Order ID:"));
            txtOrderId = new JTextField();
            panel.add(txtOrderId);

            panel.add(new JLabel("Payment Method (Cash/Card/UPI):"));
            txtMethod = new JTextField();
            panel.add(txtMethod);

            btnPay = new JButton("Pay");
            btnCancel = new JButton("Cancel");
            btnPay.addActionListener(this);
            btnCancel.addActionListener(this);

            JPanel btnPanel = new JPanel();
            btnPanel.add(btnPay);
            btnPanel.add(btnCancel);

            add(panel, BorderLayout.CENTER);
            add(btnPanel, BorderLayout.SOUTH);
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == btnPay) {
                try {
                    int orderId;
                    try {
                        orderId = Integer.parseInt(txtOrderId.getText());
                    } catch (NumberFormatException ex) {
                        throw new IllegalArgumentException("Invalid order ID format!");
                    }
                    Order order = orders.stream().filter(o -> o.id == orderId).findFirst().orElse(null);
                    if (order == null) {
                        throw new IllegalArgumentException("Order not found!");
                    }
                    String method = txtMethod.getText();
                    if (method.isEmpty()) {
                        throw new IllegalArgumentException("Payment method required!");
                    }
                    order.status = "Paid";
                    payments.add(new Payment(orderId, order.totalAmount, method));
                    JOptionPane.showMessageDialog(this, String.format("✅ Payment successful for Order #%d! Amount: ₹%.2f", orderId, order.totalAmount));
                    dispose();
                } catch (IllegalArgumentException ex) {
                    JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            } else if (e.getSource() == btnCancel) {
                dispose();
            }
        }
    }

   
    static class ViewOrdersDialog extends JDialog {
        ViewOrdersDialog(Frame parent) {
            super(parent, "View Orders", true);
            setSize(600, 400);
            setLocationRelativeTo(parent);

            DefaultTableModel model = new DefaultTableModel(new String[]{"Order ID", "Customer", "Date", "Total", "Status"}, 0);
            JTable table = new JTable(model);
            JScrollPane scrollPane = new JScrollPane(table);

            for (Order o : orders) {
                Customer c = customers.stream().filter(cust -> cust.id == o.customerId).findFirst().orElse(null);
                String customerName = c != null ? c.name : "Unknown";
                model.addRow(new Object[]{o.id, customerName, o.orderDate, o.totalAmount, o.status});
            }

            add(scrollPane);
        }
    }

  
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}