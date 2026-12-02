
package oopspackage;
import java.util.Scanner;

interface Bank
{
    public void deposit();
    public void withdraw();
    public void balance();
    public void accountDetails();
}

class SBI implements Bank
{
    Scanner sc = new Scanner(System.in);

    int balance = 5000;
    int accntno;
    int withdraw;
    int deposit;
    String bankname = "SBI";

    public void accountDetails()
    {
        System.out.println("Enter your account number:");
        accntno = sc.nextInt();

        System.out.println("Your account details");
        System.out.println("Account number: " + accntno);
        System.out.println("Bank name: " + bankname);
        System.out.println("Balance: " + balance);
    }

    public void balance()
    {
        System.out.println("Your current balance is: " + balance);
    }

    public void withdraw()
    {
        System.out.println("Enter withdrawal amount:");
        withdraw = sc.nextInt();

        balance = balance - withdraw;

        System.out.println("Final balance after withdrawal: " + balance);
    }

    public void deposit()
    {
        System.out.println("Enter deposit amount:");
        deposit = sc.nextInt();

        balance = balance + deposit;

        System.out.println("Final balance after deposit: " + balance);
    }
}

public class Bankinterface
{
    public static void main(String[] args)
    {
        SBI obj = new SBI();

        obj.accountDetails();
        obj.balance();
        obj.withdraw();
        obj.deposit();
    }
}
