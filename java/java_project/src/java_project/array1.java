package java_project;

public class array1 {
	public static void main(String args[]) {
		int[] arr= {109000,1000,12000,2000};
		int num=2147483647;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]<num) {
				num=arr[i];
				
			}
		}
		System.out.println(num);//lowest no of array
	}

}
