package java_project;

public class fibonacci {
	public static void main(String args[]) {
		int num=10;
		int first=0,second=1;
		
		System.out.println("fibonacci series:");
		
		for(int i=1;i<=num;i++) {
			System.out.println(first);
			
			int next = first + second;
			first = second;
			second = next;
		}
		
		
	}

}
