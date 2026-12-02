package arraypackage;

import java.util.Scanner;

public class Mulnumarraypg {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter row size:");
        int rowSize = sc.nextInt();

        System.out.println("Enter column size:");
        int columnSize = sc.nextInt();

        int[][] arr = new int[rowSize][columnSize];

        for (int i = 0; i < rowSize; i++) {
            for (int j = 0; j < columnSize; j++) {
                System.out.println("Enter number:");
                arr[i][j] = sc.nextInt();
            }
        }

        System.out.println("Array elements:");

        for (int i = 0; i < rowSize; i++) {
            for (int j = 0; j < columnSize; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}