package methods;

public class fourth {
	public static void main(String args[]) {
		
		employee fourth = new employee();
		
		fourth.Start();
		fourth.Stop();
		
	}

}

class employee {
	int id;
	int age;
	Double salary;
	String name;
	
	
	public void Start()
	{
		id=2;
		age=23;
		salary=450000.0;
		name="rocky";
		
	}
	
	public void Stop()
	{
		System.out.println("id:"+id);
		System.out.println("age:"+age);
		System.out.println("salary:"+salary);
		System.out.println("name:"+name);
	}
}
