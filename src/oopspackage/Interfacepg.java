package oopspackage;
interface bikeAcceleration{
	public void Bikeacc();
}
interface bike extends bikeAcceleration{
	public void wheels();
}
class yamaha implements bike{

	@Override
	public void wheels() {
		System.out.println("Bike has 2 wheels");
		
	}

	@Override
	public void Bikeacc() {
		System.out.println("Bike has acceleration");
		
	}
	
}
public class Interfacepg {

	public static void main(String[] args) {
		   yamaha obj = new yamaha();

	        obj.wheels();
	        obj.Bikeacc();
		

	}

}
