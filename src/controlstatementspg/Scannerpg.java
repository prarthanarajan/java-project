package controlstatementspg;

import java.util.Scanner;

public class Scannerpg {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a number");
	int n=sc.nextInt();
	int temp=n;
	int sum=0;
	int rem;
	while(n>0)
	{
	rem=n%10;
	sum=sum+rem*rem*rem;
	n=n/10;
	}
	if(temp==sum)
	{
		System.out.println("entered number is an armstrong number");
	}
	else
	{
		System.out.println("entered number is not an armstrong number");
	}
	}

}
