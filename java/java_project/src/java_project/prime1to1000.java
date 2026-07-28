package java_project;

public class prime1to1000 {
	public static void main(String args[]) {
		int counter=0;
		int sum=0;
		
		
		for(int num=2;num<=1000;num++) {
			boolean flag=true;
			
			for(int i=2;i<num;i++) {
				if(num%i==0) {
					flag=false;
					}
			}
			if(flag) {
				System.out.println("prime:"+num);
				counter++;
				sum=sum+num;
			}
			System.out.println("counter:"+counter);
			System.out.println("sum:"+sum);
		}
	}

}
