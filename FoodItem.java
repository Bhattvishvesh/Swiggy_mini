package com.SwiggyOOP;

public class FoodItem {

	private String itemName;
	private double price;

	public FoodItem(String itemName, double price) {
		if (itemName == null || itemName.isEmpty()) {
			System.out.println("Invalid Item Name");
			return;
		}
		if (price <= 0) {
			System.out.println("Price must be positive");
			return;
		}
		this.itemName = itemName;
		this.price = price;
	}

	public String getItemName() {
		return itemName;
	}

	public void setItemName(String itemName) {
		if (itemName != null && !itemName.isEmpty()) {
			this.itemName = itemName;
		} else {
			System.out.println("Please select Valid Item Name");
		}
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		if (price > 0.0) {
			this.price = price;
		} else {
			System.out.println("Please  Enter Valid  price!");
		}
	}

	@Override
	public String toString() {
		return itemName + " - Rs. " + price;
	}
}
