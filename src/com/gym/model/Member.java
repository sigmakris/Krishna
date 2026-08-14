package com.gym.model;

public class Member extends Person {

	private String membershipPlan;
	
	private double monthlyFees;
	
	private boolean active;
	
	public Member(int id, String name, int age, String mobileNo, String membershipPlan, double monthlyFees, boolean active) {
		
		super(id, name, age, mobileNo);
		
		this.membershipPlan=membershipPlan;
		this.monthlyFees=monthlyFees;
		this.active=active;
	}
	
	public String getMembershipPlan() {
		return membershipPlan;
	}
	public void setMembershipPlan(String membershipPlan) {
		this.membershipPlan = membershipPlan;
	}
	public double getMonthlyFees() {
		return monthlyFees;
	}
	public void setMonthlyFees(double monthlyFees) {
		this.monthlyFees=monthlyFees;
	}
	public boolean isActive() {
		return active;
	}
	public void setActive(boolean active) {
		this.active=active;
	}

	@Override
	public String toString(){
		return super.toString()
		 +" membershipPlan=" + membershipPlan + ", monthlyFees=" + monthlyFees + ", active=" + active + "] ";
	}
	
	
}
