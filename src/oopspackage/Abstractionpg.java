package oopspackage;
abstract class car {
	abstract public void speed();
	abstract public void mileage();
	
}
class kia extends car{

	@Override
	public void speed() {
		System.out.println("speed of kia");
		
	}

	@Override
	public void mileage() {
		
		System.out.println("mileage of kia");
	}
	
}
class honda extends car{

	@Override
	public void speed() {
		System.out.println("speed of honda");
		
	}

	@Override
	public void mileage() {
		System.out.println("mileage of honda");
		
	}
	
}


public class Abstractionpg {

	public static void main(String[] args) {
		kia obj=new kia();
		obj.speed();
		obj.mileage();
		honda obj1=new honda();
		obj1.speed();
		obj1.mileage();
		
		
	}

}
