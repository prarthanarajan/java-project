package controlstatementspg;
public class Nestedifpg {

	public static void main(String[] args) {
		int age=25,weight=60;
		if(age>=18)
		{
			if(weight>=50)
			{
				System.out.println("eligible for blood donation");
			}
			else
			{
				System.out.println("not eligiblr for blood donation");
			}
		}
			else
			{
				System.out.println("minor");
			}
		}
	}


