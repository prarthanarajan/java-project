package oopspackage;
class parentt
{
	public void job()
	{
		System.out.println("Doctor");
	}
	public void edu()
	{
		System.out.println("MBBS");
	}
}
class son extends parentt
{

	@Override
	public void job() {
		System.out.println("Engineer");
		
		super.job();
	}

	@Override
	public void edu() {
		System.out.println("BTECH");
		
		super.edu();
	}
	
}

public class Methodoverriding {

	public static void main(String[] args) {
		son obj=new son();
		obj.job();
		obj.edu();

	}

}
