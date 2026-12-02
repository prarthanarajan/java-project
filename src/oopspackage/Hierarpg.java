package oopspackage;
class Member
{
	String name;
	int age;
	long phonenumber;
	String address;
	int salary;
	public void printDetails()
	{
		System.out.println("name = "+name);
		System.out.println("age = "+age);
		System.out.println("phonenumber = "+phonenumber);
		System.out.println("address = "+address);
		System.out.println("salary = "+salary);
	}
}
class Employee1 extends Member 
{
    String  Memberspecialization;
    public void display()
    {
    	System.out.println("java");
    }
}

class Manager extends Member
{
    String department;
    public void display()
    {
    	System.out.println("IT");
    }
	
}
public class Hierarpg {

	public static void main(String[] args) {
		Employee1 obj =new Employee1();
		obj.name = "Meenu";
        obj.age = 20;
        obj.phonenumber = 9789445578L;
        obj.address = "Green Valley";
        obj.salary = 50000;
        obj.Memberspecialization = "Java";

		obj.printDetails();
		obj.display();
		
		Manager ob1=new Manager();
		ob1.name = "Anu";
        ob1.age = 25;
        ob1.phonenumber = 9876543210L;
        ob1.address = "Kochi";
        ob1.salary = 60000;
        ob1.department = "IT";
		ob1.printDetails();
		ob1.display();
		
		
		
		
	}

}
