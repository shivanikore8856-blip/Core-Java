package java_project;

public class evenorodd {
	public static void main(String args[]) {
		int sum = 0;
		//int counter = 0;
		boolean flag = false;
		for(int i=1; i<=500;i++) 
		{
			if(i%2!=0) {
				System.out.println(i);
				//counter++;
				sum=sum+i;
				
			}
			System.out.println(sum);
			//System.out.println("::"+counter);
		
}
		
		
		
		for(int i=2;i<sum;i++)
		{
			if(sum%i==0) {
			flag=true;
			break;
			}
		}
			if(flag==false) {
				System.out.println("prime");
				
			}
			else {
				System.out.println("not prime");
			}
		}

	}




