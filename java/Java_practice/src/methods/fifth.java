package methods;

public class fifth {
	public static void main(String args[]) {
		
		Java_uss fifth = new Java_uss();
		
		fifth.name="shivani";
		fifth.age=21;
		fifth.gender='f';
		fifth.laptop="LENOVO";
		
		Java_uss six = new Java_uss();
		
		six.name="rocky";
		six.age=23;
		six.gender='m';
		six.laptop="ASUS";
		
		System.out.println(fifth.name);
		System.out.println(fifth.age);
		System.out.println(fifth.gender);
		System.out.println(fifth.laptop);
		fifth.study();
		
		System.out.println(six.name);
		System.out.println(six.age);
		System.out.println(six.gender);
		System.out.println(six.laptop);
		six.sleep();
		
		System.out.println(Java_uss.teacher);
		System.out.println(fifth.teacher);
		
		fifth.teacher="manisha";
		System.out.println(fifth.teacher);
		System.out.println(six.teacher);
		
	}
}
		
		
		
		class Java_uss{
			
			static String teacher="mehesh";
			
			String name;
			int age;
			char gender;
			String laptop;
			
			
			public void study() {
		
				System.out.println("I am studying.....");
			}
			
			public void travel() {
			
				System.out.println("i am travelling.....");
				
				}
			public void sleep() {
				String s = "AC";
				System.out.println("i am sleeping.....");
			}
		}

