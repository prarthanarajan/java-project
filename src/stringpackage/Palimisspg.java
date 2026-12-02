package stringpackage;

import java.util.Scanner;

public class Palimisspg {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
		int length=s.length();
		String rev="";
		for(int i=length-1;i>=0;i--)
		{
			rev=rev+s.charAt(i);
			
		}
		if(s.equals(rev))
				{
			System.out.println("Entered string is palindrome");
				
				}
		else
		{
			System.out.println("Entered string is not palindrome");
		}
		
	}

}
