package oopspackage;
class Animal{
	public void eatMethod()
	{
	System.out.println("eatmethod");	
	}

public void sleepMethod()
{
	System.out.println("sleepmethod");
}
}
class Lion extends Animal
{
public void lionMethod()
{
	System.out.println("lionmethod");
}
}
class Tiger extends Animal
{
	public void tigerMethod()
	{
		System.out.println("tigermethod");
	}
}

public class Hierarchicalinh {

	public static void main(String[] args) {
		Lion obj=new Lion();
		obj.eatMethod();
		obj.lionMethod();
		
		Tiger ob1=new Tiger();
		ob1.eatMethod();
		ob1.tigerMethod();
		
		
	
	}

}
