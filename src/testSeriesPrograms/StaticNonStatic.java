package testSeriesPrograms;

class StaticNonStatic {
	int a = 1;
	static int b = 2;

	void modify() {
		a++;
		b++;
		System.out.println("a: " + a + ", b: " + b);
		staticCall();
	}

	static void staticCall() {
		StaticNonStatic obj = new StaticNonStatic();
		obj.a = 5;
		b++;
	}

	public static void main(String[] args) {
		StaticNonStatic obj = new StaticNonStatic();
		obj.modify();
		System.out.println("b: " + b);
	}
}