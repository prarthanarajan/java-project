package arraypackage;

import java.util.Scanner;

public class Numarraypg {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of array: ");
		int arraySize=sc.nextInt();
		int marks[]=new int[4];
		System.out.println("Enter array elements: ");
		for(int i=0;i<arraySize;i++)
		{
			marks[i]=sc.nextInt();
			
		}
		System.out.println("entered numbers");
		for(int i=0;i<arraySize;i++)
		{
			System.out.println(marks[i]);
		}
	}

}
