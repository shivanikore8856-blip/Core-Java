package java_project;

public class primeornot9 {
	public static void main(String args[]) {
	int counter=0;
	int number=2;
	
	while(counter<150) {
		boolean flag=true;
		for(int i=2;i<number;i++) {
			if(number%i==0) {
				flag=false;
			}
		}
		if(flag) {
			counter++;
			System.out.println("prime number:"+number);
		}
	}
																																																									

}
}
