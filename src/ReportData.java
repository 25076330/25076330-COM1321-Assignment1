/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 * COM1321 Assignment - Extreme IT Products
 * Student Name:TSHIKOSI NDIVHUWO KERIN
 * Student Number:25076330
 */
public class ReportData {

    private String productCode;
    private String productName;
    private String category;
    private double price;
    private int stockLevel;
    private String warranty;
    private double totalStockValue; 
    
    public ReportData() {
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

    public double getTotalStockValue() {
        return totalStockValue;
    }

    
    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setCategory(String category) {
        this.category = category;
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

    public void setTotalStockValue(double totalStockValue) {
        this.totalStockValue = totalStockValue;
    }
}