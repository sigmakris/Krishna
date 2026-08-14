package com.gym.main;

import com.gym.model.Member;
import com.gym.model.Person;
import com.gym.service.MemberService;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
 public static void main(String[] args) {
	 
	 Scanner sc=new Scanner(System.in);
//	 Person p=new Person(1,"Krishna",23,"7387099145");
	 
//	 System.out.println(p);
	 Member m1=new Member(1,"Krishna",23,"7387099145","Gold",3000,true);
	 
	 

	 MemberService service=new MemberService();
	
	 int choice=0;
	 
	 boolean running =true;
	 while(running) {
	 System.out.println("===================================");
	 System.out.println("     Gym Management System  ");
	 System.out.println("===================================");
	 
	 System.out.println("1. Add Member.");
	 System.out.println("2. View Member.");
	 System.out.println("3. Search Member.");
	 System.out.println("4. Update Member.");
	 System.out.println("5. Delete Member.");
	 System.out.println("6. Exit.");
	 
	 System.out.println("Enter Your Choice : ");
	 
	  choice=sc.nextInt();
	 
	 
	 switch(choice){
		 
	 case 1: 
		 int memberId;
		 while(true) {
		 try {
		 System.out.println("Enter the MemberId : ");
		  memberId=sc.nextInt();
		 
		 if(memberId<=0) {
			 System.out.println("ID must be greated than 0");
			 continue;
		 }
		 
		 if(service.isMemberIdExists(memberId)) {
			 System.out.println("Member ID already Exist.");
			 continue;	 
		 }
		 
		 break;
		 
		 }catch(InputMismatchException e) {
			 System.out.println("Id must be a number.");
			 sc.nextLine();
		 }
		 }
		 
		 String name;
		 while(true) {
			 try {
		 System.out.print("Enter the Name: ");
		  name=sc.next();
		  break;
		  
			 }catch(InputMismatchException e) {
				 System.out.println("Enter the valid name.");
				 sc.nextLine();
			 }
		 }
		 
		 int age;
	 while(true) {
		 try {
		 System.out.print("Enter the age : ");
		  age=sc.nextInt();
		  
		  if(age>0 && age<100 ) {
			  break;
		  }
		  System.out.println("Invalid Age. Please Enter age between 1 to 100");
		 }catch(InputMismatchException e) {
			 
			 System.out.println("Please Enter the Valid Number.");
			 sc.nextLine();
		 }
		 
	 }
	 
	 String mobileNo;
	 while(true) {		 
		 System.out.print("Enter the MobileNumber : ");
		  mobileNo=sc.next();
		  
		  if(mobileNo.matches("\\d{10}")) {
			  break;
		  }
		  
		  System.out.println("Invalid Mobile Number. Please enter exatly 10 digits."); 
	 }
	 
	 String membershipPlan;
	 while(true) {
		 
		 
		 System.out.print("Enter the MemberShip Plan(Gold/Silver/Plantinum) : ");
		  membershipPlan=sc.next().toLowerCase();
		  
		  if(membershipPlan.equalsIgnoreCase("gold")||
				membershipPlan.equalsIgnoreCase("Silver")||
				membershipPlan.equalsIgnoreCase("Platinum")) {
			  break;
		  }
		  
		  System.out.println("Invalid membership Plan. Please choose Gold, Silver, Platinum.");
	 
	 
	 }
	 
	 double monthlyFees;
	 while(true) {
		 
		 try {
		 System.out.print("Enter the Monthly Fees : ");
		  monthlyFees=sc.nextDouble();
		  
		  if(monthlyFees<=0) {
			  System.out.println("Fees must be greater than 0.");
			  continue;
		  }
		  break;
		 }
		 catch(InputMismatchException e) {
			 System.out.println("Please enter a valid amount.");
			 sc.nextLine();
		 }
	 }
	 
	 
	 boolean active;
	 while(true) {
		 System.out.println("Is Member Active? (true/false) : ");
		  String status=sc.next().toLowerCase();
		  
		  if(status.equals("true")) {
			  active=true;
			  break;
		  }
		  if(status.equals("false")) {
			  active=false;
			  break;
		  }
		  System.out.println("Please enter a ture or false.");
	 }
	 
	 
		 Member member=new Member(memberId,name,age,mobileNo,membershipPlan,monthlyFees,active);
		
		 service.addMember(member); 
		
		System.out.println("Member Added Successfully.");
		
		break;
	 
	 case 2:
		 service.viewMembers();
		 
		break;
		
	 case 3:
		 
		 System.out.println("Enter the Member ID : ");
		 int id=sc.nextInt();
		 
		 Member foundMember=service.searchMemberById(id);
		 if(foundMember!=null) {
			 System.out.println("Member Found");
			 System.out.println(foundMember);
		 }else {
			 System.out.println("Member Not found.");
		 }
		 
		 break;
	 case 4:
		 
		 System.out.println("Enter the Member ID : ");
		 int id1=sc.nextInt();
		 
		 System.out.println("Enter the MemberShipPlan : ");
		 String plan=sc.next();
		 
		boolean update=service.updateMembershipPlan( id1,plan);
		
		if(update) {
			System.out.println("MemberShip  updated Successfully.");
		}else {
			System.out.println("Member not found");
		}
		 
		 break;
		 
	 case 5:
		 
		 System.out.println("Enter the Member ID to delete : ");
		 int id2=sc.nextInt();
		 
		boolean deleted= service.deleteMember(id2);
		
		if(deleted) {
			System.out.println("Member Deleted Successfully.");
			
		}else {
			System.out.println("Member Not found.");
		} 
		break;
		 
	 case 6:
		 running =false;
		 System.out.println("Thank You Visit again.");
		 break;
		
	default:
		System.out.println("Invalid Choid. Please try Again.");
	 }
	 
	 
	 }
	 
//	 
//	 Member m1=new Member(2,"Bhushan",30,"7387344122","Platinum",5000,true);
//	 
//	 Member m2=new Member(3,"Chinmay",23,"3939489233","Silver",2000,true);
//	 
//	 Member m3=new Member(4,"Hari",45,"4839949303","Gold",3000,true);
//	 
//	 MemberService service=new MemberService();
	 
//	 service.addMember(m);
//	 service.addMember(m1);
//	 service.addMember(m2);
//	 service.addMember(m3);
	 
//	service.viewMembers();
	 
	 
//	Member result=service.searchMemberById(3);
//	System.out.println(result);
	 
//	 boolean updated=service.updateMembershipPlan(3, "Gold");
//	 
//	 System.out.println(updated);
//	 
//	 
//	 service.viewMembers()

//	 boolean deleted=service.DeleterMember(3);
//	 
//	 System.out.println(deleted);
//	 
//	 service.viewMembers();
 }
}
