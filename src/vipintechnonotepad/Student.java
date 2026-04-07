package vipintechnonotepad;

class Student{
	String name = "Vipin";
	int rollNumber = 1;
	
	void studentDetailsDisplay(){
		System.out.println(name);
		System.out.println(rollNumber);		
	}
	
	public static void main(String[] args){
		Student	s = new Student();
		s.studentDetailsDisplay();
	}
}