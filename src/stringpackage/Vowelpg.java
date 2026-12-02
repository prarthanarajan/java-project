package stringpackage;

import java.util.Scanner;

public class Vowelpg {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a string");
		String s=sc.next();
		char[] c=s.toCharArray();
		int vowelcount=0;
		for(char temp:c)
		{
			if(temp=='a' || temp=='e' ||temp=='i' ||temp=='o' || temp=='u')
			{
				vowelcount++;
			
			}
		}
		System.out.println("total number of vowels in entered strings: "+vowelcount);
		
		
	}

}
