package com.mycompany.productsalesreport;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProductSalesTest {
    int[][] productSales = {
        {300, 150, 700},
        {250, 200, 600}
    };
    ProductSales ps = new ProductSales();

    @Test
    public void CalculateTotalSales_ReturnTotalSales() {
        int expected = 300 + 150 + 700 + 250 + 200 + 600;
        assertEquals(expected, ps.TotalSales(productSales));
    }

    @Test
    public void AverageSales_ReturnTatalSales() {
        double expected = (double) (300 + 150 + 700 + 250 + 200 + 600) / 6;
        // Check for an expected value within a delta (0.001) for doubles
        assertEquals(expected, ps.AverageSales(productSales), 0.001); 
    }
}
