// Assignment 2

package vipintechnonotepad;

class Calculator{
	int num1 = 10;
	int num2 = 2;
	
	void add(){
		int result = num1 + num2;
		System.out.println("Addition value is : " + result);
	}

    void sub(){
		int result = num1 - num2;
		System.out.println("Subtraction value is : " + result);
	}

    void mul(){
		int result = num1 * num2;
		System.out.println("Multiplication value is : " + result);
	}
	
	void div(){
		int result = num1 / num2;
		System.out.println("Division value is : " + result);
	}	
	
	public static void main (String[] args){
		Calculator calculator = new Calculator();
		calculator.add();
		calculator.sub();
		calculator.mul();
		calculator.div();
	
	}	

}

