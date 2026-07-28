package java_project;

public class primeornot2 {
	public static void main(String args[]) {
		int num = 13425678;
		boolean flag = false;
		for(int i=2;i<num;i++) {
			flag=true;
			break;
			
			
		}
		if(flag) {
			System.out.println("prime");
		}
		else {
			System.out.println("not prime");
		}
	}

}
