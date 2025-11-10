package com.mycompany.productsalesreport;

public class ProductSalesreport 
{
    public static void main(String[] args){
        // 2D array to store sales data for each year and quarter 
        // Rows = years, Columns = Quarters
        int[][] productSales = {
            {300, 150, 700}, // Year 1
            {250, 200, 600}  // Year 2
        };

        // Create an object of ProductSales
        ProductSales ps = new ProductSales();
        
        // Display header
        System.out.println("PRODUCT SALES REPORT - 2025");
        System.out.println("----------------------------");
        
        for(int year = 0; year < productSales.length; year++){
            System.out.println("Year " + (year + 1) + " Sales:");
            for(int quarter = 0; quarter < productSales[year].length; quarter++){
                
                System.out.println("   Quarter " + (quarter + 1) + ": " + productSales[year][quarter]);
            }
            System.out.println();
        }
        
        // Display summary report
        System.out.println("------------------------------");
        System.out.println("Total Sales: " + ps.TotalSales(productSales));
        System.out.println("Average Sales: " + String.format("%.2f", ps.AverageSales(productSales)));
        System.out.println("Maximum Sale: " + ps.MaxSale(productSales));
        System.out.println("Minimum Sale: " + ps.MinSale(productSales));
        
    }
}
