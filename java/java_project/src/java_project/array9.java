package java_project;

public class array9 {
	public static void main(String args[]) {
		int sum=0;
		
		int arr[]=new int[6];
		arr[0]=10;
		arr[1]=10;
		arr[2]=10;
		arr[3]=10;
		arr[4]=10;
		arr[5]=10;
		
		for(int i=0;i<6;i++)
		{
			sum=sum+arr[i];
		}
		System.out.println(sum);
	}

}
