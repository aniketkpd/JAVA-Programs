//Abstract class
abstract class abstractClass
{
    public abstract void fun();
}


//subclass of abstract class

class subclassOfAbstractClass extends abstractClass
{
    public void fun()
    {
        System.out.println("I am happy.");
    }
}


public class Main
{
    public static void main(String[] args) 
    {
        subclassOfAbstractClass obj = new subclassOfAbstractClass();
        obj.fun();
    }
}
