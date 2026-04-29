package com.assignment.productmgmt.app;

import java.util.*;
import com.assignment.productmgmt.service.ProductService;
import com.assignment.productmgmt.model.Product;

public class MainAppClass {

    public static void main(String[] args) {

        // Create ProductService object
        ProductService service = new ProductService();

        // Add products
        service.addProducts();

        // Print original list
        List<Product> originalList = service.getProductList();
        service.printProducts("Original Product List", originalList);

        // Remove duplicates
        List<Product> uniqueList = service.removeDuplicates();
        service.printProducts("After Removing Duplicates", uniqueList);

        // Sort by Price (Comparable)
        service.sortByPrice(uniqueList);
        service.printProducts("Sorted by Price", uniqueList);

        // Sort by Rating
        service.sortByRating(uniqueList);
        service.printProducts("Sorted by Rating (High to Low)", uniqueList);

        // Sort by Name
        service.sortByName(uniqueList);
        service.printProducts("Sorted by Name (A-Z)", uniqueList);

        // Sort by Price then Rating
        service.sortByPriceThenRating(uniqueList);
        service.printProducts("Sorted by Price then Rating", uniqueList);

        // Filtering
        List<Product> priceFilter = service.filterByPrice(2000);
        service.printProducts("Products with Price >= 2000", priceFilter);

        List<Product> ratingFilter = service.filterByRating(4.3);
        service.printProducts("Products with Rating >= 4.3", ratingFilter);

        List<Product> categoryFilter = service.filterByCategory("Electronics");
        service.printProducts("Products in Electronics Category", categoryFilter);

        // Highest priced product
        Product highest = service.getHighestPricedProduct();
        System.out.println("\nHighest Priced Product:");
        System.out.println(highest);

        // Lowest rated product
        Product lowest = service.getLowestRatedProduct();
        System.out.println("\nLowest Rated Product:");
        System.out.println(lowest);

        // Group by category
        Map<String, List<Product>> grouped = service.groupByCategory();

        System.out.println("\nGrouped by Category:");
        for (String category : grouped.keySet()) {
            System.out.println("\nCategory: " + category);
            for (Product p : grouped.get(category)) {
                System.out.println(p);
            }
        }
    }
}