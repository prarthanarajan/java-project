package practicepackagepg;

import java.util.Scanner;

public class Avgvaluepg {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        int sum = 0;

        System.out.println("Enter 10 numbers");

        for(int i = 1; i <= 10; i++) 
        {
            int n = sc.nextInt();
            sum = sum + n;
        }

        double average = sum / 10.0;

        System.out.println("Average = " + average);
	}

}
