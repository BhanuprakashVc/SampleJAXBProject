/**
 * 
 */
package com.bhanuprakash.jaxb;

import java.util.*;
/**
 * 
 */
public class Sample {

	/**
	 * @param args
	 */
	
	HashMap<Integer, Boolean> map = new HashMap<>();
	int execCount = 0;
	int num = 5;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		int bad = 4;
		Boolean result = new Sample().isBadVersion(bad);
		
		
	}
	
	private Boolean isBadVersion(int bad) {
		
		if(execCount == 0) {
			Boolean bVal = false;  
			for(int i=1;i<=num;i++) {
				bVal = (i >= bad) ? (true) : (false);
				map.put(i, bVal);
			}
			execCount++;
		}
		return map.get(bad);
		
	}
	
	

}
