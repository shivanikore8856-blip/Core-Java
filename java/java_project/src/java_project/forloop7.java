package java_project;

public class forloop7 {
	public static void main(String args[]) {
		int sum=0;
		int counter=0;
		for(int i=1;i<=1000;i++) {
			if(i%2==0 && i%3==0) {
				System.out.println(i);
				counter++;
			}
		}
		System.out.println("::"+counter);
	}

}
