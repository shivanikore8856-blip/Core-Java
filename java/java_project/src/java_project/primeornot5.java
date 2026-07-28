package java_project;

public class primeornot5 {
	public static void main(String args[]) {
		int num=1309699542;
		int value=1;
		
		for(int i=2;i<num;i++) {
			if(num%i==0) {
				value=2;
				break;
			}
		}
		if(value==1) {
			System.out.println("prime");
		}
		else {
			System.out.println("composite");
		}
	}

}
