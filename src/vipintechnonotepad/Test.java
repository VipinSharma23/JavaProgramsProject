package vipintechnonotepad;

class Test{
	int x = 10;
	int y = 20;
	
	void display(){
		System.out.println(x + ":" + y); // 10 : 20
	}
	
	void updateData(){
		x = 20;
		y = 30;
	}
	
	public static void main(String[] args){
		Test test1 = new Test();
		test1.updateData();
		test1.display();
		
		Test test2 = new Test();
		test2.display();
	}
}