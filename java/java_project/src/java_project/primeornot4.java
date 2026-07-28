package java_project;

public class primeornot4 {
	public static void main(String args[]) {
		int num=2;
		int counter=0;
		int sum=0;
		
		while(counter < 251) {
			boolean flag=true;
			
			for(int i=2; i<num;i++) {
				if(num%i==0) {
					flag=false;
					break;
					}
			}
			if(flag) {
				counter++;
				sum=sum+num;
				System.out.println("prime number:"+num);
				System.out.println("counter:"+counter);
				System.out.println(sum);
			}
			num++;
			
		}
	}
}
