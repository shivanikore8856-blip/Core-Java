package java_project;

public class dowhile2 {
	public static void main(String args[]) {
		int i=1, sum=0;
		do {
			sum+=i;
			i++;
		}
		while(i<=5);
		System.out.println("sum="+sum);
	}

}
