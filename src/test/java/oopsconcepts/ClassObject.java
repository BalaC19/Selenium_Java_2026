package oopsconcepts;

class Student {
	
	String Name;
	int age;
	
	void studentinfo()
	{
		System.out.println(this.Name);
		System.out.println(this.age);
	}
	
}


public class ClassObject {

	public static void main(String[] args) {
		
		// object creation
		Student s1 = new Student();
		
		
		s1.Name = "Ram";
		s1.age = 25;
		s1.studentinfo();
		
		

	}

}
