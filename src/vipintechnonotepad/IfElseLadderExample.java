// Assignment 10

package vipintechnonotepad;

class IfElseLadderExample{
	
	void printDivisibleNumber(int num){
		if (num%5 == 0 && num%7 == 0){
			System.out.println(num + " is divisible by 5 and 7.");
		}else if (num%5 == 0){
			System.out.println(num + " is divisible by 5.");
		}else if (num%7 == 0){
			System.out.println(num + " is divisible by 7.");
		}
	}
	
	public static void main(String[] srgs){
		IfElseLadderExample ifElseLadderExample = new IfElseLadderExample();
		ifElseLadderExample.printDivisibleNumber(40);
		ifElseLadderExample.printDivisibleNumber(49);
		ifElseLadderExample.printDivisibleNumber(35);	
	}
}