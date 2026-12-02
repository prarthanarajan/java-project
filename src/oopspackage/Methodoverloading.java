
package oopspackage;

public class Methodoverloading
{
    public void add()
    {
        int a = 10, b = 20;
        int c = a + b;
        System.out.println(c);
    }

    public void add(int x, int y)
    {
        int z = x + y;
        System.out.println(z);
    }

    public void add(double a, double b)
    {
        double c = a + b;
        System.out.println(c);
    }

    public static void main(String[] args)
    {
        Methodoverloading obj = new Methodoverloading();

        obj.add();
        obj.add(10, 2);
        obj.add(10.5, 2.5);
    }
}
