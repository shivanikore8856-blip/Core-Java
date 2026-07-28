package java_project;

public class nested {
	public static void main(String args[]) {
		
		double salary=21000;
		if(salary > 25000) {
			
			if (salary > 30000 && salary < 45000)
			{
				System.out.println("medium salary....");
			}
			else
			{
				System.out.println("high salary.....");
			}
		}
		else
		{
			System.out.println("less salary.......");
		}
	}

}
