package java_project;

public class ifelse7 {
	public static void main(String args[]) {
		int age=20;
		boolean hasid=true;
		
		if(age>19) {
			if(hasid) {
				System.out.println("allowed to vote");
			}
			else {
				System.out.println("id required");
			}
		}else {
			System.out.println("not eligible to vote");
		}
	}

}
