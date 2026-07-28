package java_project;

public class String1 {
	public static void main(String args[]) {
		
//		String s = "java";
//		System.out.println(s.length());
		
//		String s = "java";
//		System.out.println(s.charAt(2));
//		
		
//		String s = "programming";
//		System.out.println(s.substring(5));
		
//		String s = "programming";
//		System.out.println(s.substring(0,7));
		
//		String s1 = "java";
//		String s2 = "java";
//		System.out.println(s1.equals(s2));
		
//		String s1 = "JAVA";
//		String s2 = "java";
//		System.out.println(s1.equalsIgnoreCase(s2));
		
		
//		System.out.println("Apple" .compareTo("banana"));
		
		
//		String s = "java programming";
//		System.out.println(s.contains("java"));
		
//		String s = "java";
//		System.out.println(s.startsWith("ja"));
		
		
//		String s = "java";
//		System.out.println(s.endsWith("va"));
		
//		String s = "programming";
//		System.out.println(s.indexOf('m'));
//		
//		String s = "programming";
//		System.out.println(s.lastIndexOf('g'));
		
//		String s = "java";
//		System.out.println(s.replace('a', 'o'));
		
		
//		String s = "java";
//		System.out.println(s.toUpperCase());
		
//		String s = "java";
//		System.out.println(s.toLowerCase());
		
//		String s = "java";
//		System.out.println(s.trim());
		
//		String s = "java";
//		System.out.println(s.strip());
		
//		String s = "     java";
//		System.out.println(s.stripLeading());
		
//		String s = "java   ";
//		System.out.println(s.stripTrailing());
		
		
//		String s = "";
//		System.out.println(s.isEmpty());
		
//		String s = " ";
//		System.out.println(s.isBlank());
		
		
//		String s1 = "shivani";
//		String s2 = "kore";
//		System.out.println(s1.concat(s2));
		
		
//		String s = "java,python,c";
//		String[] arr = s.split(",");
//		for(String x: arr)
//			System.out.println(x);
		
		
//		int n = 100;
//		String s = String.valueOf(n);
//		System.out.println(s);
		
//		String s = "java";
//		char[] ch = s.toCharArray();
//		for(char c:ch)
//			System.out.println(c);
		
		
//		String s = "i am in pune";
//		String[] arr = s.split(" ");
//		
//		for(int i=0; i<arr.length;i++)
//		{
//			System.out.println(arr[i]);
//		}
		
		
//		String s = "i am in pune";
//		String[] arr = s.split(" ");
//		for(int i=0;i<arr.length;i++)
//		{
//			for(int j=arr[i].length()-1;j>=0;j--)
//			{
//				System.out.println(arr[i].charAt(j));
//			}
//			System.out.println();
//		}
		
		
		String s = "i am in pune";
		String[] arr = s.split(" ");
		String s3 = "";
		for(int i=0;i<arr.length;i++)
		{
			String s2 = "";
			for(int j=arr[i].length()-1;j>=0;j--)
			{
				s2=s2+arr[i].charAt(j);
			}
			s3=s3+" "+s2;
		}
		System.out.println(s);
		System.out.println(s3.stripLeading());
		
		
		
		
	}

}
