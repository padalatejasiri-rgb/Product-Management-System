package com.assignment.productmgmt.comparator;
import java.util.Comparator;
import com.assignment.productmgmt.model.Product;
public class PriceComparator implements Comparator<Product> {
	public int compare(Product p1, Product p2) {
		int priceCompare=Double.compare(p1.getPrice(),p2.getPrice());
			if(priceCompare==0) {
				return Double.compare(p2.getRating(), p1.getRating());
			}
			return priceCompare;
			
		
	}

}
