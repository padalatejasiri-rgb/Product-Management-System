package com.assignment.productmgmt.model;

public class Product implements Comparable<Product>{
	private int id;
	private String name;
	private double price;
	private double rating;
	private String category;
	
	public Product(int id, String name, double price, double rating, String category) {
		this.id=id;
		this.name=name;
		this.price= price;
		this.rating=rating;
		this.category=category;
	}
	public int getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public double getPrice() {
		return price;
	}
	public double getRating() {
		return rating;
	}
	public String getCategory() {
		return category;
	}
	public String toString() {
		return "product [id=" + id +
				", name=" + name + 
				", rating=" + rating +
				", category=" + category + "]";
	}
	public boolean equals(Object o) {
		if(this==o) return true;
		if(o==null||getClass()!=o.getClass()) return false;
		
		Product product = (Product) o;
		return this.id == product.id;
	}
	public int hashCode() {
		return Integer.hashCode(id);
	}
	
	public int compareTo(Product other) {
		return Double.compare(this.price,  other.price);
	}
	

}
