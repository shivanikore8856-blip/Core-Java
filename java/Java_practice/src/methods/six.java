package methods;

public class six {
	public static void main(String args[]) {
		
		Aeroplane city = new  Aeroplane();
		
		Aeroplane one=new Aeroplane();
		Aeroplane two=new Aeroplane();
		
		one.poilt="abc";
		two.poilt="xyz";
		System.out.println(one.poilt);
		System.out.println(two.poilt);
		
		one.takeoff();
		two.takeoff();
		
	}

}
class Aeroplane{
	static String name="AIR INDIA";
	
	String poilt;

public void takeoff()

{
	System.out.println(name);
	System.out.println("plane is taking off.....");
}
}
	
