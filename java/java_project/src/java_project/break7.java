package java_project;

public class break7 {
	public static void main(String args[]) {
		int i=0;
		do {
			i++;
			
			if(i==4) {
				continue;
			}
			System.out.println(i);
		}
		while(i<6);
	}

}
