package com.gym.model;

public class Person {

	private int id;
	private String name;
	private int age;
	private String mobileNo;
	
	public Person(int id,String name,int age, String mobileNo){
		this.id=id;
		this.name=name;
		this.age=age;
		this.mobileNo=mobileNo;
		
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id=id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name=name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age=age;
	}
	public String getMobileNo() {
		return mobileNo;
	}
	public void setMobileNo(String mobileNo) {
		this.mobileNo=mobileNo;
	}
	
	@Override
	public String toString() {
		return "Member "+" [Id = "+id+ " Name = "+name+" Age = "+age+" mobileNo = "+mobileNo;
	}
}
