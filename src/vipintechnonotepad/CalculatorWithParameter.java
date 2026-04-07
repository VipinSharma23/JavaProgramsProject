// Assignment 3:  Calculator Example with parameters

package vipintechnonotepad;

class CalculatorWithParameter{
	
	void add(int num1, int num2){
		int result = num1 + num2;
		System.out.println("Addition value is : " + result);
	}

    void sub(int num1, int num2){
		int result = num1 - num2;
		System.out.println("Subtraction value is : " + result);
	}

    void mul(int num1, int num2){
		int result = num1 * num2;
		System.out.println("Multiplication value is : " + result);
	}
	
	void div(int num1, int num2){
		int result = num1 / num2;
		System.out.println("Division value is : " + result);
	}	
	
	public static void main (String[] args){
		CalculatorWithParameter calculatorWithParameter = new CalculatorWithParameter();
		calculatorWithParameter.add(100, 50);
		calculatorWithParameter.sub(40, 10);
		calculatorWithParameter.mul(10, 20);
		calculatorWithParameter.div(20, 2);	
	}	
}

