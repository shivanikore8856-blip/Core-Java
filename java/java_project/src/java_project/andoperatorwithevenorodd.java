package java_project;

public class andoperatorwithevenorodd {
	public static void main (String args[]) {
		int sum = 0;
		int counter=0;
		for (int i=1;i<=10;i++)
		{
			if(i%2==0 && i%3==0)
			{
				sum=sum+i;
				counter++;
			}
			System.out.println(sum);
			                                                                                                                                      
		}
	}
	

}
