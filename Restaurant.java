package com.SwiggyOOP;

public class Restaurant {
	private String restaurantName;// change
	private FoodItem[] menulist;

	Restaurant(String restaurantName, FoodItem[] menulist) {
		if (restaurantName.isEmpty() || restaurantName.isBlank() || menulist.length == 0) 
		{
			System.out.print("Enter Restaurant Name OR ");
			System.out.println("Menu is Empty");
		} else {
			this.restaurantName = restaurantName;
			this.menulist = menulist;
		}

		setMenulist(menulist);
	}

	public void setRestaurantName(String restaurantName) {
		if (restaurantName.isEmpty() || restaurantName.isBlank()) {
			System.out.println("Enter Restaurant Name");
		} else {
			this.restaurantName = restaurantName;
		}
	}

	public void setMenulist(FoodItem[] menulist) {
		if (menulist.length == 0) {
			System.out.println("Menu is Empty");
			System.exit(0);
		} else {
			this.menulist = menulist;
		}
	}

	public void displayMenu() {
		System.out.println("Select Items:");
		for (int i = 0; i < menulist.length; i++) {
			System.out.println((i+1)+". "+menulist[i]);
		}
	}
	
	public FoodItem getItem(int no)
	{
		for (int i = 0; i < menulist.length; i++) {
			if((no-1)==i)
			{
				return menulist[i];
			}
		}
		System.out.println("Invalid Item number");
		return null;
	}
}
