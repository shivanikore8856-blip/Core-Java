package java_project;

public class arraylowest {
	public static void main(String args[]) {
		int[] arr = {1000,1010,1020,2000};
		int num=214748647;
		
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]<num){
				num=arr[i];
			}
		}
		System.out.println(num);
	}
}

