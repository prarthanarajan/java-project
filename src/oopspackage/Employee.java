package oopspackage;

public class Employee {
	int empid;
	String empname;
	String empdesignation;
	public void printDetails()
	{
		System.out.println("Employee id :"+empid);
		System.out.println("Employee name :"+empname);
		System.out.println("Employee designation :"+empdesignation);
	}


	public static void main(String[] args) {
		Employee emp1=new Employee();
		emp1.empid=101;
		emp1.empname="meenu";
		emp1.empdesignation="doctor";
		emp1.printDetails();
		
		Employee emp2=new Employee();
		emp2.empid=102;
		emp2.empname="meenusomz";
		emp2.empdesignation="singer";
		emp2.printDetails();
	}

}
