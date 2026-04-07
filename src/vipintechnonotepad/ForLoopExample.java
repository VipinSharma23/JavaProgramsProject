// Assignment 11

package vipintechnonotepad;

class ForLoopExample{
	
	void printNumbers(){
		for(int num=1; num <= 10; num++){
			System.out.println(num);
		}
	}
	
	void printNumberdeUserDefinedRange(int startValue, int endValue){
		for(int strValue = startValue; strValue <= endValue; strValue++){
			System.out.println(strValue);
		}
	}
	
	public static void main(String[] args){	
		ForLoopExample forLoopExample = new ForLoopExample();
		forLoopExample.printNumbers();
		System.out.println("---------");
		forLoopExample.printNumberdeUserDefinedRange(10, 20);
	}
}



//Write a method to print 1 to 10 numbers using for loop.
//Write a method print all the numbers from user defined range.
