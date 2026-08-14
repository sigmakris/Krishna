package com.gym.service;

import java.util.ArrayList;
import java.util.Iterator;

import com.gym.model.Member;

public class MemberService {

	private ArrayList<Member> members=new ArrayList<>();
	
	
	public boolean isMemberIdExists(int id) {
		for(Member m:members) {
			if(m.getId()==id) {
				return true;
			}
		}
		return false;
	}
	public void addMember(Member member) {
		
		members.add(member);
	}
	
	public void viewMembers() {
		
		
		for(Member m:members) {
			
			System.out.println(m);
		}
		
	}
		public Member searchMemberById(int id) {
			
			for(Member m:members) {
				if(m.getId()==id) {
					return m;
				}
			}
			return null;
		}
		
		public boolean updateMembershipPlan(int id, String newPlan) {
			
			Member member=searchMemberById(id);
			
			if(member!=null) {
				member.setMembershipPlan(newPlan);
				return true;
			}
			return false;
		}
		
		public boolean deleteMember(int id) {
			
			Iterator<Member> it=members.iterator();
			
			while(it.hasNext()) {
				Member member=it.next();
				
				if(member.getId()==id) {
					it.remove();
					
					return true;
				}
			}
			return false;
		}
	}

