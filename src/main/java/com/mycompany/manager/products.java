/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.manager;

/**
 *
 * @author trevor mulalo vele,25013415
 */
import java.util.Scanner;
public class products {
    Scanner input = new Scanner(System.in);

    
    int maxProducts = 100;

    // Arrays used to store product information
    String[] productCode = new String[maxProducts];
    String[] productName = new String[maxProducts];
    String[] productCategory = new String[maxProducts];
    String[] productWarranty = new String[maxProducts];
    double[] productPrice = new double[maxProducts];
    int[] productStock = new int[maxProducts];
    String[] productSupplier = new String[maxProducts];

    // Counts the number of products saved
    int productCount = 0;


    
    // DISPLAY MENU
    
    public void DisplayMenu() {

        int choice;

        do {

            System.out.println();
            System.out.println("****************************************");
            System.out.println("       BRIGHT FUTURE TECHNOLOGIES APPLICATION");
            System.out.println("****************************************");
            System.out.println("enter (1) to launch menu or any other key to exit");
            input.nextInt();
            
            
            System.out.println("Please select on of the following menu items: ");

            
            System.out.println("1. Capture a new product");
            System.out.println("2. Search for a product");
            System.out.println("3. Update a product");
            System.out.println("4. Delete a product");
            System.out.println("5. Print product report");
            System.out.println("6. Exit application");
            

            System.out.print("Enter your choice: ");

            choice = input.nextInt();
            input.nextLine();

            // Choose a method according to the user's choice
            switch (choice) {

                case 1:
                    CaptureProduct();
                    break;

                case 2:
                    SearchProduct();
                    break;

                case 3:
                    UpdateProduct();
                    break;

                case 4:
                    DeleteProduct();
                    break;

                case 5:
                    PrintReport();
                    break;

                case 6:
                    ExitApplication();
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 6);
    }


    
    // CAPTURE PRODUCT
   

    public void CaptureProduct() {

        // Check if there is space for another product
        if (productCount >= maxProducts) {

            System.out.println("Product storage is full.");
            return;
        }

        System.out.println();
        System.out.println("========================================");
        System.out.println("          CAPTURE NEW PRODUCT");
        System.out.println("========================================");

        // Enter product code
        System.out.print("Enter product code: ");
        productCode[productCount] = input.nextLine();

        // Enter product name
        System.out.print("Enter product name: ");
        productName[productCount] = input.nextLine();


        
        // PRODUCT CATEGORY
       

        int categoryChoice;

        do {

            System.out.println();
            System.out.println("Select product category:");
            System.out.println("1. Desktop Computer");
            System.out.println("2. Laptop");
            System.out.println("3. Tablet");
            System.out.println("4. Printer");
            System.out.println("5. Gaming Console");

            System.out.print("Enter category: ");

            categoryChoice = input.nextInt();
            input.nextLine();

            if (categoryChoice == 1) {

                productCategory[productCount] = "Desktop Computer";

            } else if (categoryChoice == 2) {

                productCategory[productCount] = "Laptop";

            } else if (categoryChoice == 3) {

                productCategory[productCount] = "Tablet";

            } else if (categoryChoice == 4) {

                productCategory[productCount] = "Printer";

            } else if (categoryChoice == 5) {

                productCategory[productCount] = "Gaming Console";

            } else {

                System.out.println("Invalid category. Please choose 1-5.");
            }

        } while (categoryChoice < 1 || categoryChoice > 5);


        
        // WARRANTY
        

        System.out.println();
        System.out.println("Warranty options:");
        System.out.println("Enter 1 for six-month warranty.");
        System.out.println("Enter any other key for two-year warranty.");

        String warrantyChoice = input.nextLine();

        // 1 means six months
        // Any other key means two years
        if (warrantyChoice.equals("1")) {

            productWarranty[productCount] = "6 months";

        } else {

            productWarranty[productCount] = "2 years";
        }


        
        // PRICE
        

        System.out.print("Enter product price: ");

        productPrice[productCount] = input.nextDouble();


        
        // STOCK
        

        System.out.print("Enter stock level: ");

        productStock[productCount] = input.nextInt();
        input.nextLine();


        
        // SUPPLIER
        
        System.out.print("Enter supplier name: ");

        productSupplier[productCount] = input.nextLine();


        // Increase the number of products
        productCount++;

        // Display successful message
        SaveProduct();
    }


    
    // SAVE PRODUCT
    

    public void SaveProduct() {

        System.out.println();
        System.out.println("Product details have been saved successfully!");
    }


    
    // SEARCH PRODUCT
   
    public void SearchProduct() {

        System.out.println();
        System.out.println("========================================");
        System.out.println("            SEARCH PRODUCT");
        System.out.println("========================================");

        System.out.print("Enter product code: ");

        String searchCode = input.nextLine();

        // Search through the saved products
        for (int i = 0; i < productCount; i++) {

            // Compare the entered code with the stored code
            if (productCode[i].equalsIgnoreCase(searchCode)) {

                System.out.println();
                System.out.println("PRODUCT FOUND");
                System.out.println("----------------------------------------");

                System.out.println("Product Code: " + productCode[i]);
                System.out.println("Product Name: " + productName[i]);
                System.out.println("Category: " + productCategory[i]);
                System.out.println("Warranty: " + productWarranty[i]);
                System.out.println("Price: R" + productPrice[i]);
                System.out.println("Stock: " + productStock[i]);
                System.out.println("Supplier: " + productSupplier[i]);

                return;
            }
        }

        // Product was not found
        System.out.println("The product cannot be located.");
    }


    
    // UPDATE PRODUCT
    

    public void UpdateProduct() {

        System.out.println();
        System.out.println("========================================");
        System.out.println("            UPDATE PRODUCT");
        System.out.println("========================================");

        System.out.print("Enter product code: ");

        String updateCode = input.nextLine();

        // Search for the product
        for (int i = 0; i < productCount; i++) {

            if (productCode[i].equalsIgnoreCase(updateCode)) {

                
                // UPDATE WARRANTY
                

                System.out.print("Update warranty? (y/n): ");

                String answer = input.nextLine();

                if (answer.equalsIgnoreCase("y")) {

                    System.out.println("Enter 1 for six months.");
                    System.out.println("Any other key for two years.");

                    String warranty = input.nextLine();

                    if (warranty.equals("1")) {

                        productWarranty[i] = "6 months";

                    } else {

                        productWarranty[i] = "2 years";
                    }
                }


                
                // UPDATE PRICE
               

                System.out.print("Update price? (y/n): ");

                answer = input.nextLine();

                if (answer.equalsIgnoreCase("y")) {

                    System.out.print("Enter new price: ");

                    productPrice[i] = input.nextDouble();
                    input.nextLine();
                }


                
                // UPDATE STOCK
               

                System.out.print("Update stock? (y/n): ");

                answer = input.nextLine();

                if (answer.equalsIgnoreCase("y")) {

                    System.out.print("Enter new stock: ");

                    productStock[i] = input.nextInt();
                    input.nextLine();
                }

                System.out.println("Product updated successfully!");

                return;
            }
        }

        System.out.println("The product cannot be located.");
    }


    
    // DELETE PRODUCT
    

    public void DeleteProduct() {

        System.out.println();
        System.out.println("========================================");
        System.out.println("            DELETE PRODUCT");
        System.out.println("========================================");

        System.out.print("Enter product code: ");

        String deleteCode = input.nextLine();

        // Search for the product
        for (int i = 0; i < productCount; i++) {

            if (productCode[i].equalsIgnoreCase(deleteCode)) {

                // Ask for confirmation
                System.out.print("Are you sure you want to delete this product? (y/n): ");

                String answer = input.nextLine();

                if (answer.equalsIgnoreCase("y")) {

                    // Move the products after this product backwards
                    for (int j = i; j < productCount - 1; j++) {

                        productCode[j] = productCode[j + 1];
                        productName[j] = productName[j + 1];
                        productCategory[j] = productCategory[j + 1];
                        productWarranty[j] = productWarranty[j + 1];
                        productPrice[j] = productPrice[j + 1];
                        productStock[j] = productStock[j + 1];
                        productSupplier[j] = productSupplier[j + 1];
                    }

                    // Reduce the number of products
                    productCount--;

                    System.out.println("Product deleted successfully!");

                } else {

                    System.out.println("Product was not deleted.");
                }

                return;
            }
        }

        System.out.println("The product cannot be located.");
    }


    
    // PRINT REPORT
    

    public void PrintReport() {

        System.out.println();
        System.out.println("========================================");
        System.out.println("             PRODUCT REPORT");
        System.out.println("========================================");

        // Check if there are products
        if (productCount == 0) {

            System.out.println("There are no products to display.");
            return;
        }

        // Display every product
        for (int i = 0; i < productCount; i++) {

            // Create ReportData object
            ReportData report = new ReportData();

            // Put product information into ReportData
            report.setProductCode(productCode[i]);
            report.setProductName(productName[i]);
            report.setProductCategory(productCategory[i]);
            report.setProductWarranty(productWarranty[i]);
            report.setProductPrice(productPrice[i]);
            report.setProductStock(productStock[i]);
            report.setProductSupplier(productSupplier[i]);


            System.out.println();
            System.out.println("Product " + (i + 1));
            System.out.println("----------------------------------------");

            System.out.println("Code: " + report.getProductCode());
            System.out.println("Name: " + report.getProductName());
            System.out.println("Category: " + report.getProductCategory());
            System.out.println("Warranty: " + report.getProductWarranty());
            System.out.println("Price: R" + report.getProductPrice());
            System.out.println("Stock: " + report.getProductStock());
            System.out.println("Supplier: " + report.getProductSupplier());
        }
    }


    
    // EXIT APPLICATION
    

    public void ExitApplication() {

        System.out.println();
        System.out.println("BRIGH FUTURE TECHNOLOGIES APPLICATION");
        System.out.println("Goodbye!");
    }


    
    // REPORT DATA CLASS
   
    static class ReportData {

        // Product information
        private String productCode;
        private String productName;
        private String productCategory;
        private String productWarranty;
        private double productPrice;
        private int productStock;
        private String productSupplier;


        // Product code getter and setter
        public String getProductCode() {
            return productCode;
        }

        public void setProductCode(String productCode) {
            this.productCode = productCode;
        }


        // Product name getter and setter
        public String getProductName() {
            return productName;
        }

        public void setProductName(String productName) {
            this.productName = productName;
        }


        // Category getter and setter
        public String getProductCategory() {
            return productCategory;
        }
           
        public void setProductCategory(String productCategory) {
            this.productCategory = productCategory;
        }


        // Warranty getter and setter
        public String getProductWarranty() {
            return productWarranty;
        }

        public void setProductWarranty(String productWarranty) {
            this.productWarranty = productWarranty;
        }


        //price getter and setter
        public double getProductPrice() {
            return productPrice;
        }

        public void setProductPrice(double productPrice) {
            this.productPrice = productPrice;
        }

//productstock and setter
        
        public int getProductStock() {
            return productStock;
        }

        public void setProductStock(int productStock) {
            this.productStock = productStock;
        }


        //supplier getter and setter
        public String getProductSupplier() {
            return productSupplier;
        }

        public void setProductSupplier(String productSupplier) {
            this.productSupplier = productSupplier;
        }
    }
}




