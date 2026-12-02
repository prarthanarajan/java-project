package oopspackage;

public class Methodpg {
	//method without return type & without parameters
	public void add()
	{
		int a=10,b=20;
				int c=a+b;
				System.out.println(c);
		 }
	//method with return type & without parameters
	public int sub()
	{
		int a=20,b=10;
		int c=a-b;
		return c;
		
	}
	//method without return type & with parameters
	public void mul(int a,int b)
	{
	int c=a*b;
	System.out.println(c);
	}
	//with return type with parameter
	public int div(int a,int b)
	{
		int c=a/b;
		return c;
	}
	

	public static void main(String[] args) {
		Methodpg obj=new Methodpg();
		obj.add();
		obj.mul(10,20);
		System.out.println(obj.sub());
		System.out.println(obj.div(10,2));
		
		
	}

}
