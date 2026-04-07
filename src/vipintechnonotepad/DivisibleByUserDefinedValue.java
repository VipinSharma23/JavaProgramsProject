// Assignment 12

package vipintechnonotepad;

class DivisibleByUserDefinedValue{

	void printDivisibleNumber(int startValue, int endValue){
		for (int strValue = startValue; strValue <= endValue; strValue++){
			int num = strValue;
		    if (num%3 == 0 && num%7 == 0){
			System.out.println(num + " is divisible by 3 and 7.");
			}
		}		
	}
	
	public static void main(String[] args){
		DivisibleByUserDefinedValue divisibleByUserDefinedValue = new DivisibleByUserDefinedValue();
		divisibleByUserDefinedValue.printDivisibleNumber(1,100);
		System.out.println("---------");
		divisibleByUserDefinedValue.printDivisibleNumber(10,50);
	}
}
