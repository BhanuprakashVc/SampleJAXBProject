package com.bhanuprakash.corejava.examples;

import java.util.Arrays;

enum EnumTest {
		GREEN("green"),
		RED("red"),
		BLUE("blue");

		private String paramVal;
	
		public String getParamVal() {
			return paramVal;
		}

		public void setParamVal(String paramVal) {
			this.paramVal = paramVal;
		}

		private EnumTest(String param1) { }
	
}

public class EnumPractise {
	public static void main(String args[]) {
		EnumTest et = EnumTest.RED;
		System.out.println(Arrays.toString(et.RED.values()));
	}
}
