package practicepackagepg;

import java.util.Scanner;

public class Sumofevenoddpg {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int even=0;
		int odd=0;

        System.out.println("enter a 5 numbers");
       
		for(int i=1;i<=5;i++)

		{
			int n = sc.nextInt();
		if(n%2==0)
		{
			even=even+n;
			
		}
		else
		{
			odd=odd+n;
		}
		}
		System.out.println("Even="+even);
		System.out.println("odd="+odd);
	}

}
