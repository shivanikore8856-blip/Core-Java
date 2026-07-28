package java_project;

public class primeornot6 {
	public static void main(String args[]) {
		int number=79;
		boolean flag=false;
		
		for(int i=2;i<number;i++) {
			if(number%i==0) {
				flag=true;
			}
		}
		if(flag) {
			System.out.println("non-prime");
		}
		else {
			System.out.println("prime");
		}
	}

}
