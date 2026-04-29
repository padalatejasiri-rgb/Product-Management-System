package com.assignment.productmgmt.service;

import java.util.*;
import com.assignment.productmgmt.model.Product;
import com.assignment.productmgmt.comparator.RatingComparator;
import com.assignment.productmgmt.comparator.NameComparator;
import com.assignment.productmgmt.comparator.PriceComparator;

public class ProductService {

    // Variable
    private List<Product> productList = new ArrayList<>();

    // 1. addProducts()
    public void addProducts() {
        productList.add(new Product(1, "Mobile", 15000, 4.5, "Electronics"));
        productList.add(new Product(2, "Laptop", 55000, 4.7, "Electronics"));
        productList.add(new Product(3, "Shoes", 2000, 4.2, "Fashion"));
        productList.add(new Product(4, "Watch", 3000, 4.3, "Accessories"));
        productList.add(new Product(5, "Headphones", 2500, 4.4, "Electronics"));
        productList.add(new Product(6, "Bag", 1200, 4.1, "Fashion"));
        productList.add(new Product(7, "Tablet", 20000, 4.6, "Electronics"));
        productList.add(new Product(8, "Camera", 45000, 4.8, "Electronics"));

        // duplicates
        productList.add(new Product(1, "Mobile Duplicate", 14000, 4.0, "Electronics"));
        productList.add(new Product(3, "Shoes Duplicate", 1800, 3.9, "Fashion"));
    }

    public List<Product> getProductList() {
        return productList;
    }

    // 2. printProducts()
    public void printProducts(String title, List<Product> list) {
        System.out.println("\n==== " + title + " ====");
        for (Product p : list) {
            System.out.println(p);
        }
    }

    // 3. removeDuplicates()
    public List<Product> removeDuplicates() {
        Set<Product> set = new LinkedHashSet<>(productList);
        return new ArrayList<>(set);
    }

    // 4. sortByPrice()
    public void sortByPrice(List<Product> list) {
        Collections.sort(list);
    }

    // 5. sortByRating()
    public void sortByRating(List<Product> list) {
        Collections.sort(list, new RatingComparator());
    }

    // 6. sortByName()
    public void sortByName(List<Product> list) {
        Collections.sort(list, new NameComparator());
    }

    // 7. sortByPriceThenRating()
    public void sortByPriceThenRating(List<Product> list) {
        Collections.sort(list, new PriceComparator());
    }

    // 8. filterByPrice()
    public List<Product> filterByPrice(double price) {
        List<Product> result = new ArrayList<>();
        for (Product p : productList) {
            if (p.getPrice() >= price) {
                result.add(p);
            }
        }
        return result;
    }

    // 9. filterByRating()
    public List<Product> filterByRating(double rating) {
        List<Product> result = new ArrayList<>();
        for (Product p : productList) {
            if (p.getRating() >= rating) {
                result.add(p);
            }
        }
        return result;
    }

    // 10. filterByCategory()
    public List<Product> filterByCategory(String category) {
        List<Product> result = new ArrayList<>();
        for (Product p : productList) {
            if (p.getCategory().equalsIgnoreCase(category)) {
                result.add(p);
            }
        }
        return result;
    }

    // 11. getHighestPricedProduct()
    public Product getHighestPricedProduct() {
        if (productList.isEmpty()) return null;

        Product max = productList.get(0);
        for (Product p : productList) {
            if (p.getPrice() > max.getPrice()) {
                max = p;
            }
        }
        return max;
    }

    // 12. getLowestRatedProduct()
    public Product getLowestRatedProduct() {
        if (productList.isEmpty()) return null;

        Product min = productList.get(0);
        for (Product p : productList) {
            if (p.getRating() < min.getRating()) {
                min = p;
            }
        }
        return min;
    }

    // 13. groupByCategory()
    public Map<String, List<Product>> groupByCategory() {
        Map<String, List<Product>> map = new HashMap<>();

        for (Product p : productList) {
            String category = p.getCategory();

            if (!map.containsKey(category)) {
                map.put(category, new ArrayList<>());
            }

            map.get(category).add(p);
        }

        return map;
    }
}