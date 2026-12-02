package oopspackage;

public class Areapg {
	//method without return type & without parameters
	public void area()
	{
		int a=20,b=20;
		int c=a*b;
		System.out.println(c); 
	}
	//method with return type & without parameters
	public int arearect()
	{
	int a=10;
	int b=a*a;
	return b;
	}
	//with return type with parameter
	public int areatri(int a,int b)
	{
		int c=(a*b)/2;
		return c;
	}
	//method without return type & with parameters
		public void areacirc(int r)
		{
			double c=3.14*r*r;
			System.out.println(c);
		}

	public static void main(String[] args) {
	Areapg obj=new Areapg();
	obj.area();
	System.out.println(obj.arearect()); 
	System.out.println(obj.areatri(10,20)); 
	obj.areacirc(10);
	

	}
}
	


