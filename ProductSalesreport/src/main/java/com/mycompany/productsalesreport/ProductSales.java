package com.mycompany.productsalesreport;

public class ProductSales implements IProductSales {
    
    @Override
    public int TotalSales(int[][] productSales){
        int total = 0;
        for (int[] year : productSales) {
            for(int sale : year){
                total += sale;
            }
        }
        return total;
    }
    
    @Override
    public double AverageSales(int[][] productSales) { 
       int total = TotalSales(productSales); // Use the TotalSales method
       int count = 0;
       for (int[] year : productSales) {
           count += year.length; // Count total number of sales entries
       }
       return (double) total / count; 
    }

    @Override
    public int MaxSale(int[][] productSales) {
        int maxSale = Integer.MIN_VALUE; // Start with the smallest possible integer
        for (int[] year : productSales) {
            for (int sale : year) {
                if (sale > maxSale) {
                    maxSale = sale;
                }
            }
        }
        return maxSale;
    }

    @Override
    public int MinSale(int[][] productSales) {
        int minSale = Integer.MAX_VALUE; // Start with the largest possible integer
        for (int[] year : productSales) {
            for (int sale : year) {
                if (sale < minSale) {
                    minSale = sale;
                }
            }
        }
        return minSale;
    }
}
