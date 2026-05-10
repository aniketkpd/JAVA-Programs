//use of super()

class A
{
    public A(int num)
    {
        System.out.println("Constructor of A " + num);
    }
}
class B extends A
{ 
    public B(int num2)
    {
        super(6);
        System.out.println("Constructor of B "+num2);
    }
    
}

public class Main
{
    public static void main(String args[])
    {
        B obj = new B(5);
    }
}