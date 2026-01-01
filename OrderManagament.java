package com.SwiggyOOP;

public class OrderManagament 
{
	private  int orderId;
    private static int counter = 1001;   
	private FoodItem food[];
	private int qty[];
	
	public OrderManagament(FoodItem []food,int[] qty)
	{
		  if (food.length != qty.length) {
	            System.out.println("Food & Quantity mismatch");
	            return;
	        }
		  else {

		    this.orderId = counter++;
	        this.food = food;
	        this.qty = qty;
		  }
	}
	public double calculateBill()
	{
		double bill = 0;
		  for (int i = 0; i < food.length; i++) {
			  
		  if(qty[i]<0)
		  {
			  System.out.println("Invalid Quntity for"+food[i].getItemName());
			  continue;
		  }
			bill += food[i].getPrice() * qty[i];
		}
		  return bill;
	}
	public  int getOrderId() {
		return orderId;
	}

	
	  public void displayOrder() {
	        System.out.println("Order ID: " + orderId);
	        for (int i = 0; i < food.length; i++) {
	            System.out.println(
	                food[i].getItemName() +
	                " x " + qty[i] +
	                " = Rs. " + (food[i].getPrice() * qty[i])
	            );
	        }
	        System.out.println("Total Bill: Rs. " + calculateBill());
	    }
}
