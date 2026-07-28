package java_pratice;

public class second {
	public static void main(String args[]) {
		
		
		Student first = new Student();
		
		
		System.out.println(first.StudentAge);
		System.out.println(first.StudentName);
		System.out.println(first.StudentId);
		System.out.println(first.StudentStandard);
		
		 Student second = new Student();
		 
		 System.out.println(second.StudentAge);
		 System.out.println(second.StudentId);
		 System.out.println(second.StudentName);
		 System.out.println(second.StudentStandard);
		
		
		
		
		class Student{
			
			int StudentAge;
			int StudentId;
			int StudentName;
			int StudentStandard;
			
			
		}
	}

}
