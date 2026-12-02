package oopspackage;
//single level inheritance
class parent
{
	int age;

public void famName() {
	System.out.println("Family name");
}
}
class child extends parent
{
	public void insta()
	{
		System.out.println("insta id");
	}
}


public class Inheritancepg {

	public static void main(String[] args) {
		child ob=new child();
		ob.insta();
		ob.famName();
	}

}
