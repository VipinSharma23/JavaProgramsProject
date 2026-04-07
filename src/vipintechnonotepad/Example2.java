package vipintechnonotepad;

class Example2{
	int x = 10;
	int y = 20;
	
	void updateData(){
		int x = 100;
		x = x + y;
	}
	
	void updateInfo(){
		y = y + x;
	}
	
	public static void main(String[] args){
		Example2 example2_1 = new Example2();
		example2_1.updateData();
		example2_1.updateInfo();
		example2_1.updateInfo();
		
		Example2 example2_2 = new Example2();
		example2_2.updateInfo();
		
		System.out.println(example2_1.y + " " + example2_2.x);
	}
}