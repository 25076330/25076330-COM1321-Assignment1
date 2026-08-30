/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 * COM1321 Assignment - Extreme IT Products
 * Student Name:TSHIKOSI NDIVHUWO KERIN
 * Student Number:25076330
 */
public class Main {

    public static void main(String[] args) {

        Products products = new Products();
        boolean running = true;

        while (running) {
            int choice = products.DisplayMenu();

            switch (choice) {
                case 1 ->
                    products.CaptureProduct();
                case 2 ->
                    products.SearchProduct();
                case 3 ->
                    products.DeleteProduct();
                case 4 ->
                    products.UpdateProduct();
                case 5 ->
                    products.DisplayReport();
                case 6 -> {
                    products.ExitApplication();
                    running = false;
                }
                default ->
                    System.out.println("\nInvalid menu option. Please choose a number between 1 and 6.");
            }
        }
    }
}
