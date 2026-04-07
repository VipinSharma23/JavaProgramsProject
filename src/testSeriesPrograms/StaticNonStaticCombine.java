package testSeriesPrograms;

class StaticNonStaticCombine {
	int a = 5;
	static int b = 10;

	void nonStaticMethod() {
		System.out.println("Non-static: a = " + a + ", b = " + b);
		staticMethod();
	}

	static void staticMethod() {
		StaticNonStaticCombine obj = new StaticNonStaticCombine();
		obj.a = b;
		System.out.println("Static: a = " + obj.a + ", b = " + b);
		b++;
	}

	public static void main(String[] args) {
		StaticNonStaticCombine obj = new StaticNonStaticCombine();
		obj.nonStaticMethod();
	}
}