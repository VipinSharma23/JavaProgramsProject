package vipintechnonotepad;

class MultipleObjectExample{
	int x = 1;
	static int y = 2;
	
	void ProcessData(){
		int x = 10;
		int y = 20; 
		
		x = x + y;
		y++;

		MultipleObjectExample multipleObjectExample = new MultipleObjectExample();
		multipleObjectExample.display();
		System.out.println(multipleObjectExample.x + " : " + y);
	}
	
	void display(){
		System.out.println(x + y);
	}
	
	public static void main(String[] args){
		MultipleObjectExample multipleObjectExample = new MultipleObjectExample();
		multipleObjectExample.ProcessData();
		System.out.println(multipleObjectExample.x + " : " + y);
	}
}