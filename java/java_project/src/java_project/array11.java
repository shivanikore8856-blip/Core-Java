package java_project;

public class array11 {
	public static void main(String args[])
	{
		int[]arr=new int[100];
		int sum=0;
		
		for(int i=0;i<arr.length;i++) {
			arr[i]=i;
		}
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==0) {
				continue;
			}
			if(arr[i]%2==0) {
				System.out.println(arr[i]);
				sum=sum+arr[i];
			}
		}
		System.out.println("sum="+sum);
		
	}

}
