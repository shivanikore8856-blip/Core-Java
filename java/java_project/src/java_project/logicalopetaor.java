package java_project;

public class logicalopetaor {
	public static void main(String args[]) {
		//System.out.println((3>2)&& (5>2));//T-T=T
		//System.out.println((3>2)&&(5<2));//T-F=F
		//System.out.println((3<2)&&(5>2));//F-T=F
		//System.out.println((3<2)&& (5<2));//F-F=F (AND OPERATOR)
		
		//System.out.println((3>2)|| (5>2));// T-T=T
		//System.out.println((3>2)|| (5<2));// T-F=T
		//System.out.println((3<2) || (5>2));// F-T=T
		//System.out.println((3<2) || (5<2));// F-F=F  (OR OPERATOR)
		
		System.out.println(!(3>2)); // true=false
		System.out.println(!(3<2)); // false=true (NOT OPERATOR)
	}  

}
