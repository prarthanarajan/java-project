package oopspackage;

public class Student {
	int stId;
	String stName;
	Student(int id,String nme)
	{
		this.stId=id;
		this.stName=nme;
	}
	public void PrintDetails()
	{
		System.out.println("studentid:"+stId);
		System.out.println("studentname:"+stName);
	}

	public static void main(String[] args) {
		Student s1=new Student(101,"somz");
		s1.PrintDetails();
		
	}

}
