package com.SwiggyOOP;

	
class User{
	private String  name;
	private String  phoneNo;
	private String email;
	private String address;

	User(String name,String phoneNo,String email,String address){
		setName(name);
		setPhoneNo(phoneNo);
		setEmail(email);
		setAddress(address);
	}
	public void setName(String name) {
		if(name==null||name.isEmpty())
		{
			System.err.println("Eanter Valid Name");
			System.exit(0);
		}
		else {
		this.name = name;
		}
	}
	public void setPhoneNo(String phoneNo) {
			if(phoneNo.matches("\\d{10}"))
			{
			this.phoneNo = phoneNo;
		
			}
			else {
				System.err.println("Enter Valid Number");
				System.exit(0);
			
			}
			
	}
	public void setEmail(String email) {
		if(email==null||email.isEmpty())
		{
			System.err.println("Eanter Valid Mail");
			System.exit(0);
		}
		else {
		
		this.email = email;
		}
	}
	public void setAddress(String address) {
		if(address==null||address.isEmpty())
		{
			System.err.println("Eanter Valid Address");
			System.exit(0);
		}
		else {
		
		this.address = address;
		}
	}
	public String getName() {
		return name;
	}
	public String getPhoneNo() {
		return phoneNo;
	}
	
	public String getEmail() {
		return email;
	}
	public String getAddress() {
		return address;
	}
public String userDetails() {
	return "User Name :"+name+
			"\nPhone No :"+phoneNo
			+"\nE - Mail :"+email+
			"\nAddress :"+address;
}	
}
class Customer extends User{
	Customer(String name,String phoneNo,String email,String address){
		super(name,phoneNo,email,address);
	}
}




