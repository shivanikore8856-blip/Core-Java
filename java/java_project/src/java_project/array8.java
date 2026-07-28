package java_project;

public class array8 {
	public static void main(String args[]) {
		int[]arr=new int[10000];
		
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=i;
		}
		for(int i=0;i<arr.length;i++)
		{
			System.out.println(arr[i]);
			System.out.println("******");
		}
	}

}
