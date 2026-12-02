package oopspackage;
class Tvremote
{
	public void switches()
	{
	System.out.println("switch method");
	}

public void button()
{
	System.out.println("button method");
}
}
class SmartTvRemote extends Tvremote
{
public void color()
{
	System.out.println("colors method");
}
	
}
class Tv extends SmartTvRemote
{
	public void signal()
	{
		System.out.println("signal method");
	}
}
public class Remote {
	

	public static void main(String[] args) {
		Tv obj=new Tv();
		obj.switches();
		obj.button();
		obj.color();
		obj.signal();
		
		
	}

}
