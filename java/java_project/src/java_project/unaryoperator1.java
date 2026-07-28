package java_project;

public class unaryoperator1 {
	public static void main(String args[]) {
		//int age=20;
		//System.out.println(--age+(age--)-(--age)+(++age)-(age++)+age);//40
		
		//int age=20;
		//System.out.println(++age+(--age)-(age--)+(++age)-(age++)+(age--)+age);//62
		
		//int age=21;
		//System.out.println((age++)-(age--)+(age++)-(--age)-(age++));//-22
		
		//int a=10;
		//System.out.println((++a)-(a--)+(a++)-(--a)+(a--)+(a++));//19
		
		//int a=10;
		//int b=20;
		//System.out.println(a++ + ++b + --a - b--);//20
		
		//int a=10;
		//int b=10;
		//System.out.println(--a + a-- - ++a + b++ - --b + b-- + ++b);//29
		
		//int a=10;
		//System.out.println(++a  + a++ - a++ - --a + a-- - a++ + ++a);//12
		
		//int a=10;
		//int a1=20;
		//System.out.println(a++ - ++a + --a + a-- + ++a1 - a1++ + ++a);//31
		
		//int age = 35;
		//int num = 25;
		//System.out.println(age++ + ++num + age-- - +age);//62
		
		int b=25;
		System.out.println(b++ + --b + ++b - b-- + b++);//75
		
	}

}
