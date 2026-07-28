package java_pratice;

public class Fourth {
	public static void main(String args[]) {
		
		Teacher Fourth = new Teacher();
		
		Fourth.Teachername = "vidya";
		Fourth.TeacherId = 120;
		Fourth.TeacherSalary = 100000;
		Fourth.TeacherSurname = "kanole";
		
		System.out.println(Fourth.Teachername);
		System.out.println(Fourth.TeacherId);
		System.out.println(Fourth.TeacherSalary);
		System.out.println(Fourth.TeacherSurname);
		System.out.println(" ");
		
		
		employe fifth = new employe();
		
		fifth.employename = "shradha";
		fifth.employeid = 111;
		fifth.employesalary = 30000;
		fifth.employecatagory = "open";
		
		System.out.println(fifth.employename);
		System.out.println(fifth.employeid);
		System.out.println(fifth.employesalary);
		System.out.println(fifth.employecatagory);
		System.out.println(" ");
		
		
		
		
		
		CEO six = new CEO();
		
		six.CEOname = "Ansh";
		six.CEOsalary  = 100000000;
		six.CEOcar = "marcedes-benz";
		six.CEOcategory = "obc";
		
		System.out.println(six.CEOname);
		System.out.println(six.CEOcar);
		System.out.println(six.CEOcategory);
		System.out.println(six.CEOsalary);
		System.out.println(" ");
		
		
	}
}

		class Teacher{
			String Teachername;
			int TeacherId;
			int TeacherSalary;
			String TeacherSurname;
			
		}
		
		 class employe{
			 String employename;
			 int employesalary;
			 int employeid;
			 String employecatagory;
		 }
		 
		 class CEO {
			 String CEOname;
			 int CEOsalary;
			 String CEOcategory;
			 String CEOcar;
		 }

