package java_project;

public class array6 {
	public static void main(String args[]) {
		int[]arr=new int[5];
		
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=40;
			
			arr[1]=40;
			arr[2]=40;
			arr[3]=40;
			arr[4]=40;
		}
		System.out.println(arr[3]*2);
	}

}
