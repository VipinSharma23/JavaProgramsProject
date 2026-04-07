package vipintechnonotepad;

class Example7{
	int num1 = 10;
	int num2 = 20;
	
	void updateData(){
		num1 = num1 + num2;
	}
	
	void processData(){
		num1 = num1/5;
	}
	
	void display(){
		if(num1 == num2){
			System.out.println("hi");
		}
		System.out.println("ok");
		if(num1 > num2){
			System.out.println("hello");
			System.out.println("good");
		}else{
			System.out.println("pune");
			System.out.println("really?");
		}
		System.out.println("very good");
	}
	
	public static void main(String[] args){
		Example7 example7 = new Example7();
		example7.updateData();
		example7.display();
	}
}