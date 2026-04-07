package vipintechnonotepad;

class Example3{
	int num = 100; //110
	
	void updateData(){
		num = 100;
		num = num + 10;
		System.out.println(num);
	}
	
	void display(){
		System.out.println(num);
	}
	
	public static void main(String[] args){
		Example3 example3 = new Example3();
		example3.updateData();
		example3.updateData();
		example3.updateData();
		example3.updateData();
		example3.display();
	}
}