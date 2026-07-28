package java_project;

public class primeornot7 {
	public static void main(String args[]) {
		int sum=0;
		for(int i=1;i<=500;i++) {
			if(i%2==0) {
				System.out.println("even:"+i);
				sum=sum+i;
			}
		}
		System.out.println(sum);
		
		boolean flag=true;
		for(int i=2;i<sum;i++) {
			if(sum%i==0) {
				flag=false;
				break;
			}
		}
		if(flag) {
			System.out.println("prime");
		}
		else {
			System.out.println("composite");
		}
	}

}
