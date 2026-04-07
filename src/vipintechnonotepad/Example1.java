package vipintechnonotepad;

class UserName{
	String name;
}

public class Example1{
	public static void main(String[] args) {
		Student s1 = new Student();
        s1.name = "Jagdish";
        Student s2 = s1; 
        s2.name = "Rahul";
        System.out.println(s1.name);
    }
}
