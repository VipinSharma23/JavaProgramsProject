// Assignment 1

package vipintechnonotepad;

class Employee{
	String name = "Vipin";
	int age = 33;
	String deptName = "QA";
	
	void DisplayEmpDetails(){
		
		System.out.println(age);	
        System.out.println(deptName);		
	}
	
	void updateAge(){
		age = 35;
	}	
	
	public static void main(String[] args){
		Employee employee = new Employee();
		employee.DisplayEmpDetails();
		employee.updateAge();
		System.out.println(employee.name);
		System.out.println(employee.age);	
        System.out.println(employee.deptName);	
	}
}