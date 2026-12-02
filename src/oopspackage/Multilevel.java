package oopspackage;
class Dog
{
	public void dogMethod()
	{
		System.out.println("Dog details");
	}
}
class Babydog extends Dog
{
	public void babyMethod()
	{
		System.out.println("Babydog details");
	}
}
class Pup extends Babydog
{
	public void pupmethod()
	{
		System.out.println("Pup details");
	}
}
public class Multilevel {

	public static void main(String[] args) {
		Pup ob=new Pup();
		ob.pupmethod();
		ob.babyMethod();
		ob.dogMethod();

	}

}
