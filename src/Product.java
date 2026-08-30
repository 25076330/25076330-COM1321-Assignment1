/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 * COM1321 Assignment - Extreme IT Products
 * Student Name:TSHIKOSI NDIVHUWO KERIN
 * Student Number:25076330
*/
public class Product {

    private final String productCode;   
    private final String productName;   
    private final String category;      
    private double price;         
    private int stockLevel;       
    private String warranty;      
    
    public Product(String productCode, String productName, String category,
                    double price, int stockLevel, String warranty) {
        this.productCode = productCode;
        this.productName = productName;
        this.category = category;
        this.price = price;
        this.stockLevel = stockLevel;
        this.warranty = warranty;
    }

    public String getProductCode() {
        return productCode;
    }

    public String getProductName() {
        return productName;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public int getStockLevel() {
        return stockLevel;
    }

    public String getWarranty() {
        return warranty;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setStockLevel(int stockLevel) {
        this.stockLevel = stockLevel;
    }

    public void setWarranty(String warranty) {
        this.warranty = warranty;
    }

    @Override
    public String toString() {
        return "Product Code   : " + productCode + "\n" +
               "Product Name   : " + productName + "\n" +
               "Category       : " + category + "\n" +
               "Price          : R" + String.format("%.2f", price) + "\n" +
               "Stock Level    : " + stockLevel + "\n" +
               "Warranty       : " + warranty;
    }
}
