package com.to;

import java.io.Serializable;

public class UserDTO implements Serializable{

	 private static final long serialVersionUID = 1L;

	    private int id;
	    private String name;
	    private String position;
	    private String phone_number;
	    private String address;
	    private double salary;
	    
	    public UserDTO() {}
	    
	    public UserDTO(int id,String name,String position,String phone_number,String address, double salary) {
	    	this.id=id;
	    	this.name=name;
	    	this.position=position;
	    	this.phone_number=phone_number;
	    	this.address=address;
	    	this.salary=salary;
	    	
	    	System.out.println("We are in UserDTO");
	    }

		public int getId() {
//			System.out.println("inside getId method");
			return id;
		}

		public void setId(int id) {
			this.id = id;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public String getPosition() {
			return position;
		}

		public void setPosition(String position) {
			this.position = position;
		}

		public String getPhone_number() {
			return phone_number;
		}

		public void setPhone_number(String phone_number) {
			this.phone_number = phone_number;
		}

		public String getAddress() {
			return address;
		}

		public void setAddress(String address) {
			this.address = address;
		}

		public double getSalary() {
			return salary;
		}

		public void setSalary(double salary) {
			this.salary = salary;
		}
	    
		@Override
		public String toString() {
	        return "UserDTO{id=" + id + ", name='" + name + "', position='" + position + "', phone_number='" + phone_number+"', address='" + address +"', salary='"+ salary +"'}";
		}
	    
	
}
