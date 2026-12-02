
package oopspackage;

public class Acessmodi
{
    // Public method
    public void add()
    {
        int a = 10, b = 20;
        System.out.println(a + b);
    }

    // Private method
    private void sub()
    {
        int a = 20, b = 10;
        System.out.println(a - b);
    }

    // Protected method
    protected void mul()
    {
        int a = 10, b = 20;
        System.out.println(a * b);
    }

    // Default method
    void div()
    {
        int a = 10, b = 2;
        System.out.println(a / b);
    }

    public static void main(String[] args)
    {
        Acessmodi obj = new Acessmodi();

        obj.add();
        obj.sub();
        obj.mul();
        obj.div();
    }
}
