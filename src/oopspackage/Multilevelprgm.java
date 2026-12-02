package oopspackage;

class BasicAnimal
{
    public void eat()
    {
        System.out.println("Animal is eating");
    }

    public void sleep()
    {
        System.out.println("Animal is sleeping");
    }
}

class  Monkey extends BasicAnimal
{
    public void jump()
    {
        System.out.println("Monkey is jumping");
    }

    public void bite()
    {
        System.out.println("Monkey is biting");
    }
}

class Human extends Monkey
{
    public void speak()
    {
        System.out.println("Human is speaking");
    }
}
public class Multilevelprgm
{
	

    public static void main(String[] args)
    {
        Human obj = new Human();

        obj.jump();
        obj.bite();
        obj.speak();
        obj.eat();
        obj.sleep();
    }
}