package vipintechnonotepad;

public class Example8 {

	void calulation(int a, int b) {
		int result = a / b + a % b;
		System.out.println(result);
	}

	public static void main(String[] args) {

		Example8 calulation = new Example8();
		int x = 10;
		int y = 3;
		calulation.calulation(x, y);
	}
}
