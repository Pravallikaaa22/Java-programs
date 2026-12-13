package com.arrays;

import java.util.ArrayList;

public class MissingList {

	public static void main(String[] args) {
		ArrayList<Integer> p1 = new ArrayList<Integer>();
		p1.add(1);
		p1.add(3);
		p1.add(5);
		p1.add(7);
		p1.add(9);
		
		
		for(int i = 1; i <=10; i++) {
			if(!p1.contains(i)) {
				System.out.println(i); 
	
			}
		}
	
		

	}

}
